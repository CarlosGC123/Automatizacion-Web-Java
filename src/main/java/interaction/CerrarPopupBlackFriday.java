package interaction;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import page.LaCuracao.LaCuracaoPage;
import util.FormatoConsola;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Cierra el popup de Black Friday (HubSpot). Busca el botón X con Selenium puro (sin las esperas
 * de Serenity) en el documento principal, en sus shadow roots abiertos y en iframes anidados,
 * incluidos los iframes que viven dentro de shadow roots.
 */
public class CerrarPopupBlackFriday implements Task {

    private static final Duration INTERVALO_CONSULTA = Duration.ofMillis(250);
    private static final Duration TIEMPO_CONFIRMAR_CIERRE = Duration.ofSeconds(3);
    private static final int PROFUNDIDAD_MAXIMA_FRAMES = 4;

    private static final String JS_BUSCAR_EN_SHADOW_DOM =
            "var css = arguments[0]; var encontrados = [];"
                    + "function recorrer(raiz) {"
                    + "  var coincidencias = raiz.querySelectorAll(css);"
                    + "  for (var i = 0; i < coincidencias.length; i++) { encontrados.push(coincidencias[i]); }"
                    + "  var todos = raiz.querySelectorAll('*');"
                    + "  for (var j = 0; j < todos.length; j++) {"
                    + "    if (todos[j].shadowRoot) { recorrer(todos[j].shadowRoot); }"
                    + "  }"
                    + "}"
                    + "recorrer(document); return encontrados;";

    private static final String JS_CLIC_EN_PUNTO =
            "var x = arguments[0], y = arguments[1];"
                    + "var el = document.elementFromPoint(x, y); if (!el) { return null; }"
                    + "['mousedown', 'mouseup', 'click'].forEach(function(tipo) {"
                    + "  el.dispatchEvent(new MouseEvent(tipo, {bubbles: true, cancelable: true, view: window,"
                    + "    clientX: x, clientY: y}));"
                    + "});"
                    + "return el.tagName + (el.id ? '#' + el.id : '');";

    private final Duration tiempoEspera;

    private CerrarPopupBlackFriday(Duration tiempoEspera) {
        this.tiempoEspera = tiempoEspera;
    }

    public static CerrarPopupBlackFriday siEstaVisible() {
        return new CerrarPopupBlackFriday(Duration.ZERO);
    }

    public static CerrarPopupBlackFriday esperarHasta(Duration tiempoEspera) {
        return new CerrarPopupBlackFriday(tiempoEspera);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        WebDriver navegador = BrowseTheWeb.as(actor).getDriver();
        By porXpath = By.xpath(LaCuracaoPage.BOTON_CERRAR_POPUP_BLACK_FRIDAY.getCssOrXPathSelector());
        String css = LaCuracaoPage.BOTON_CERRAR_POPUP_BLACK_FRIDAY_CSS.getCssOrXPathSelector();

        try {
            PopupEncontrado popup = localizarPopup(navegador, porXpath, css);
            if (popup == null) {
                popup = esperarPopup(navegador, porXpath, css);
            }
            if (popup == null) {
                return;
            }
            cerrarYVerificar(navegador, porXpath, css, popup);
        } finally {
            volverAlDocumentoPrincipal(navegador);
        }
    }

    private PopupEncontrado esperarPopup(WebDriver navegador, By porXpath, String css) {
        if (tiempoEspera.isZero()) {
            FormatoConsola.info("El popup de Black Friday no está presente; se continúa con el escenario.");
            return null;
        }

        FormatoConsola.info("Esperando hasta " + tiempoEspera.toSeconds() + " segundos a que aparezca el popup.");
        try {
            return new WebDriverWait(navegador, tiempoEspera)
                    .pollingEvery(INTERVALO_CONSULTA)
                    .ignoring(WebDriverException.class)
                    .until(driver -> localizarPopup(navegador, porXpath, css));
        } catch (TimeoutException popupNoPresente) {
            FormatoConsola.advertencia("El popup no apareció durante la espera; se continúa con el escenario.");
            diagnosticar(navegador);
            return null;
        }
    }

    private PopupEncontrado localizarPopup(WebDriver navegador, By porXpath, String css) {
        volverAlDocumentoPrincipal(navegador);
        List<WebElement> rutaFrames = new ArrayList<>();
        WebElement boton = buscarBoton(navegador, porXpath, css, rutaFrames, 0);
        if (boton == null) {
            volverAlDocumentoPrincipal(navegador);
            return null;
        }
        return new PopupEncontrado(boton, rutaFrames.isEmpty() ? null : rutaFrames.get(0), rutaFrames.size());
    }

    private WebElement buscarBoton(WebDriver navegador, By porXpath, String css,
                                   List<WebElement> rutaFrames, int profundidad) {
        for (WebElement candidato : navegador.findElements(porXpath)) {
            if (estaVisible(candidato)) {
                return candidato;
            }
        }
        for (WebElement candidato : buscarEnTodoElDom(navegador, css)) {
            if (estaVisible(candidato)) {
                return candidato;
            }
        }

        if (profundidad >= PROFUNDIDAD_MAXIMA_FRAMES) {
            return null;
        }

        for (WebElement frame : buscarEnTodoElDom(navegador, "iframe, frame")) {
            // isDisplayed no evalúa el contenedor padre: un iframe oculto conserva su botón "visible" por dentro
            if (!estaVisible(frame)) {
                continue;
            }
            try {
                navegador.switchTo().frame(frame);
            } catch (WebDriverException frameNoDisponible) {
                continue;
            }
            rutaFrames.add(frame);
            WebElement boton = buscarBoton(navegador, porXpath, css, rutaFrames, profundidad + 1);
            if (boton != null) {
                return boton;
            }
            rutaFrames.remove(rutaFrames.size() - 1);
            navegador.switchTo().parentFrame();
        }
        return null;
    }

    @SuppressWarnings("unchecked")
    private List<WebElement> buscarEnTodoElDom(WebDriver navegador, String css) {
        try {
            Object resultado = ((JavascriptExecutor) navegador).executeScript(JS_BUSCAR_EN_SHADOW_DOM, css);
            return resultado instanceof List ? (List<WebElement>) resultado : Collections.emptyList();
        } catch (WebDriverException error) {
            return Collections.emptyList();
        }
    }

    private boolean estaVisible(WebElement elemento) {
        try {
            return elemento.isDisplayed();
        } catch (WebDriverException elementoCambiante) {
            return false;
        }
    }

    private void cerrarYVerificar(WebDriver navegador, By porXpath, String css, PopupEncontrado popup) {
        FormatoConsola.exito("Popup de Black Friday encontrado (" + popup.descripcionUbicacion() + ").");

        FormatoConsola.paso("Intentando cerrar el popup con el botón X.");
        hacerClicEnBoton(navegador, popup.boton);
        if (esperarCierre(navegador, porXpath, css)) {
            FormatoConsola.exito("Cierre confirmado mediante el botón X.");
            return;
        }

        FormatoConsola.advertencia("El botón X no cerró el popup; se intentará un clic fuera de la caja.");
        try {
            hacerClicFueraDelPopup(navegador, popup.framePrincipal);
        } catch (WebDriverException error) {
            FormatoConsola.error("Falló el clic fuera del popup: " + error.getMessage());
        }

        if (esperarCierre(navegador, porXpath, css)) {
            FormatoConsola.exito("Cierre confirmado mediante el clic fuera de la caja.");
            return;
        }

        FormatoConsola.error("El popup continúa visible tras intentar el botón X y el clic exterior.");
        throw new AssertionError("No se pudo cerrar el popup de Black Friday con el botón X ni con el clic exterior.");
    }

    private boolean hacerClicEnBoton(WebDriver navegador, WebElement boton) {
        try {
            boton.click();
            FormatoConsola.info("Clic nativo ejecutado sobre el botón X.");
            return true;
        } catch (WebDriverException errorNativo) {
            if (!estaVisible(boton)) {
                FormatoConsola.info("El clic nativo lanzó un aviso, pero el botón X ya no está visible: el popup se cerró.");
                return true;
            }
            FormatoConsola.advertencia("Clic nativo no disponible (" + resumir(errorNativo)
                    + "); se intenta clic por JavaScript.");
        }
        try {
            ((JavascriptExecutor) navegador).executeScript("arguments[0].click();", boton);
            FormatoConsola.info("Clic por JavaScript ejecutado sobre el botón X.");
            return true;
        } catch (WebDriverException errorJs) {
            if (!estaVisible(boton)) {
                FormatoConsola.info("El clic por JavaScript lanzó un aviso, pero el botón X ya no está visible: el popup se cerró.");
                return true;
            }
            FormatoConsola.advertencia("Clic por JavaScript falló: " + resumir(errorJs));
            return false;
        }
    }

    private boolean esperarCierre(WebDriver navegador, By porXpath, String css) {
        FormatoConsola.info("Verificando que el popup haya desaparecido.");
        try {
            new WebDriverWait(navegador, TIEMPO_CONFIRMAR_CIERRE)
                    .pollingEvery(INTERVALO_CONSULTA)
                    .ignoring(WebDriverException.class)
                    .until(driver -> localizarPopup(navegador, porXpath, css) == null);
            return true;
        } catch (TimeoutException cierreNoConfirmado) {
            return false;
        }
    }

    private void hacerClicFueraDelPopup(WebDriver navegador, WebElement framePrincipal) {
        volverAlDocumentoPrincipal(navegador);
        JavascriptExecutor javascript = (JavascriptExecutor) navegador;
        int ancho = ((Number) javascript.executeScript("return window.innerWidth;")).intValue();
        int alto = ((Number) javascript.executeScript("return window.innerHeight;")).intValue();

        int x = 5;
        int y = 5;
        if (framePrincipal != null) {
            try {
                Rectangle caja = framePrincipal.getRect();
                if (caja.getX() > 10) {
                    x = caja.getX() / 2;
                    y = limitar(caja.getY() + caja.getHeight() / 2, alto);
                } else if (caja.getX() + caja.getWidth() < ancho - 10) {
                    x = (caja.getX() + caja.getWidth() + ancho) / 2;
                    y = limitar(caja.getY() + caja.getHeight() / 2, alto);
                } else if (caja.getY() > 10) {
                    x = limitar(caja.getX() + caja.getWidth() / 2, ancho);
                    y = caja.getY() / 2;
                } else if (caja.getY() + caja.getHeight() < alto - 10) {
                    x = limitar(caja.getX() + caja.getWidth() / 2, ancho);
                    y = (caja.getY() + caja.getHeight() + alto) / 2;
                }
            } catch (WebDriverException frameCambiante) {
                FormatoConsola.advertencia("No se pudo medir el iframe; se usa la esquina superior izquierda.");
            }
        }

        FormatoConsola.paso("Haciendo clic fuera de la caja del popup en (" + x + ", " + y + ").");
        Object objetivo = javascript.executeScript(JS_CLIC_EN_PUNTO, x, y);
        FormatoConsola.info("Elemento que recibió el clic exterior: " + objetivo);
    }

    private int limitar(int coordenada, int limite) {
        return Math.max(2, Math.min(coordenada, limite - 2));
    }

    private void diagnosticar(WebDriver navegador) {
        try {
            volverAlDocumentoPrincipal(navegador);
            List<WebElement> frames = buscarEnTodoElDom(navegador, "iframe, frame");
            FormatoConsola.info("Diagnóstico → URL: " + navegador.getCurrentUrl() + " | iframes detectados: " + frames.size());
            for (WebElement frame : frames) {
                FormatoConsola.info("Diagnóstico → iframe id='" + frame.getAttribute("id") + "' class='"
                        + frame.getAttribute("class") + "' visible=" + estaVisible(frame)
                        + " src='" + resumir(frame.getAttribute("src")) + "'");
            }
        } catch (WebDriverException error) {
            FormatoConsola.advertencia("No se pudo generar el diagnóstico: " + resumir(error));
        }
    }

    private void volverAlDocumentoPrincipal(WebDriver navegador) {
        try {
            navegador.switchTo().defaultContent();
        } catch (WebDriverException ignorada) {
            // si el navegador no responde, el siguiente paso reportará el error real
        }
    }

    private String resumir(Throwable error) {
        return resumir(error.getMessage());
    }

    private String resumir(String texto) {
        if (texto == null) {
            return "";
        }
        String linea = texto.split("\\R", 2)[0];
        return linea.length() > 120 ? linea.substring(0, 120) + "..." : linea;
    }

    private static class PopupEncontrado {
        private final WebElement boton;
        private final WebElement framePrincipal;
        private final int nivelesDeFrame;

        private PopupEncontrado(WebElement boton, WebElement framePrincipal, int nivelesDeFrame) {
            this.boton = boton;
            this.framePrincipal = framePrincipal;
            this.nivelesDeFrame = nivelesDeFrame;
        }

        private String descripcionUbicacion() {
            return nivelesDeFrame == 0 ? "documento principal" : "iframe, nivel " + nivelesDeFrame;
        }
    }
}
