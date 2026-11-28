package interaction;

import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchFrameException;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import page.LaCuracao.LaCuracaoPage;
import util.FormatoConsola;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class CerrarPopupBlackFriday implements Task {

    private static final Duration INTERVALO_CONSULTA = Duration.ofMillis(200);
    private static final Duration TIEMPO_CONFIRMAR_CIERRE = Duration.ofSeconds(3);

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
        Target botonCerrar = LaCuracaoPage.BOTON_CERRAR_POPUP_BLACK_FRIDAY;
        WebDriver navegador = BrowseTheWeb.as(actor).getDriver();
        FormatoConsola.info("Buscando el popup de Black Friday en la página y sus iframes.");

        PopupEncontrado popup;
        if (tiempoEspera.isZero()) {
            popup = buscarPopup(actor, navegador, botonCerrar);
            if (popup == null) {
                FormatoConsola.info("El popup no está visible; se continúa con el escenario.");
                return;
            }
        } else {
            FormatoConsola.info("Esperando hasta " + tiempoEspera.toSeconds()
                    + " segundos para detectar el popup.");
            try {
                popup = new WebDriverWait(navegador, tiempoEspera)
                        .pollingEvery(INTERVALO_CONSULTA)
                        .until(driver -> buscarPopup(actor, navegador, botonCerrar));
            } catch (org.openqa.selenium.TimeoutException popupNoPresente) {
                FormatoConsola.advertencia("El popup no apareció durante la espera; se continúa con el escenario.");
                return;
            }
        }

        String contexto = popup.framePrincipal == null ? "documento principal" : "iframe";
        FormatoConsola.exito("Popup de Black Friday encontrado en el " + contexto + ".");
        cerrarYVerificar(actor, navegador, botonCerrar, popup);
    }

    private PopupEncontrado buscarPopup(Actor actor, WebDriver navegador, Target botonCerrar) {
        navegador.switchTo().defaultContent();
        List<WebElement> rutaFrames = new ArrayList<>();
        WebElementFacade elementoCerrar = buscarEnDocumento(actor, navegador, botonCerrar, rutaFrames);
        if (elementoCerrar == null) {
            return null;
        }

        WebElement framePrincipal = rutaFrames.isEmpty() ? null : rutaFrames.get(0);
        return new PopupEncontrado(elementoCerrar, framePrincipal);
    }

    private WebElementFacade buscarEnDocumento(Actor actor, WebDriver navegador, Target botonCerrar,
                                                List<WebElement> rutaFrames) {
        WebElementFacade elementoCerrar = botonCerrar.resolveFor(actor);
        if (elementoCerrar.isCurrentlyVisible()) {
            return elementoCerrar;
        }

        List<WebElement> frames = navegador.findElements(By.cssSelector("iframe, frame"));
        for (WebElement frame : frames) {
            try {
                navegador.switchTo().frame(frame);
            } catch (NoSuchFrameException | StaleElementReferenceException frameCambiante) {
                continue;
            }

            rutaFrames.add(frame);
            boolean popupEncontrado = false;
            try {
                WebElementFacade elementoEnFrame = buscarEnDocumento(actor, navegador, botonCerrar, rutaFrames);
                if (elementoEnFrame != null) {
                    popupEncontrado = true;
                    return elementoEnFrame;
                }
            } finally {
                if (!popupEncontrado) {
                    rutaFrames.remove(rutaFrames.size() - 1);
                    navegador.switchTo().parentFrame();
                }
            }
        }
        return null;
    }

    private void cerrarYVerificar(Actor actor, WebDriver navegador, Target botonCerrar, PopupEncontrado popup) {
        boolean clicEnBotonRealizado = false;
        FormatoConsola.paso("Intentando cerrar el popup con el botón X.");
        try {
            popup.botonCerrar.click();
            clicEnBotonRealizado = true;
        } catch (WebDriverException error) {
            FormatoConsola.advertencia("No se pudo completar el clic en X: " + error.getMessage());
        }

        if (clicEnBotonRealizado && esperarCierre(actor, navegador, botonCerrar)) {
            FormatoConsola.exito("Cierre del popup confirmado mediante el botón X.");
            return;
        }

        FormatoConsola.advertencia("El botón X no cerró el popup; se intentará hacer clic fuera de la caja.");
        try {
            hacerClicFueraDelPopup(navegador, popup.framePrincipal);
        } catch (WebDriverException error) {
            FormatoConsola.error("Falló el clic fuera del popup: " + error.getMessage());
            throw error;
        }

        if (esperarCierre(actor, navegador, botonCerrar)) {
            FormatoConsola.exito("Cierre del popup confirmado mediante el clic fuera de la caja.");
            return;
        }

        FormatoConsola.error("El popup continúa visible después de intentar ambos mecanismos de cierre.");
        throw new AssertionError("No se pudo cerrar el popup de Black Friday con el botón X ni con el clic exterior.");
    }

    private boolean esperarCierre(Actor actor, WebDriver navegador, Target botonCerrar) {
        FormatoConsola.info("Verificando que el popup haya desaparecido.");
        try {
            new WebDriverWait(navegador, TIEMPO_CONFIRMAR_CIERRE)
                    .pollingEvery(INTERVALO_CONSULTA)
                    .until(driver -> buscarPopup(actor, navegador, botonCerrar) == null);
            return true;
        } catch (org.openqa.selenium.TimeoutException cierreNoConfirmado) {
            return false;
        }
    }

    private void hacerClicFueraDelPopup(WebDriver navegador, WebElement framePrincipal) {
        navegador.switchTo().defaultContent();
        JavascriptExecutor javascript = (JavascriptExecutor) navegador;
        int anchoViewport = ((Number) javascript.executeScript("return window.innerWidth;")).intValue();
        int altoViewport = ((Number) javascript.executeScript("return window.innerHeight;")).intValue();

        int x = 5;
        int y = 5;
        if (framePrincipal != null) {
            Rectangle rectangulo = framePrincipal.getRect();
            if (rectangulo.getX() > 8) {
                x = rectangulo.getX() - 4;
                y = limitar(rectangulo.getY() + rectangulo.getHeight() / 2, altoViewport);
            } else if (rectangulo.getX() + rectangulo.getWidth() < anchoViewport - 8) {
                x = rectangulo.getX() + rectangulo.getWidth() + 4;
                y = limitar(rectangulo.getY() + rectangulo.getHeight() / 2, altoViewport);
            } else if (rectangulo.getY() > 8) {
                x = limitar(rectangulo.getX() + rectangulo.getWidth() / 2, anchoViewport);
                y = rectangulo.getY() - 4;
            } else if (rectangulo.getY() + rectangulo.getHeight() < altoViewport - 8) {
                x = limitar(rectangulo.getX() + rectangulo.getWidth() / 2, anchoViewport);
                y = rectangulo.getY() + rectangulo.getHeight() + 4;
            }
        }

        WebElement superficie = (WebElement) javascript.executeScript(
                "return document.elementFromPoint(arguments[0], arguments[1]);", x, y);
        if (superficie == null) {
            FormatoConsola.error("No se encontró una superficie para hacer clic fuera del popup.");
            throw new IllegalStateException("No se encontró una superficie fuera del popup.");
        }

        List<?> limites = (List<?>) javascript.executeScript(
                "var r = arguments[0].getBoundingClientRect(); return [r.left, r.top, r.width, r.height];",
                superficie);
        double centroX = ((Number) limites.get(0)).doubleValue() + ((Number) limites.get(2)).doubleValue() / 2;
        double centroY = ((Number) limites.get(1)).doubleValue() + ((Number) limites.get(3)).doubleValue() / 2;
        int offsetX = (int) Math.round(x - centroX);
        int offsetY = (int) Math.round(y - centroY);

        FormatoConsola.paso("Haciendo clic fuera de la caja del popup en (" + x + ", " + y + ").");
        new Actions(navegador).moveToElement(superficie, offsetX, offsetY).click().perform();
    }

    private int limitar(int coordenada, int limite) {
        return Math.max(2, Math.min(coordenada, limite - 2));
    }

    private static class PopupEncontrado {
        private final WebElementFacade botonCerrar;
        private final WebElement framePrincipal;

        private PopupEncontrado(WebElementFacade botonCerrar, WebElement framePrincipal) {
            this.botonCerrar = botonCerrar;
            this.framePrincipal = framePrincipal;
        }
    }
}
