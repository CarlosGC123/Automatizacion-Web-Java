package interaction;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.support.ui.WebDriverWait;
import page.LaCuracao.LaCuracaoPage;
import util.FormatoConsola;

import java.time.Duration;

public class CerrarPopupBlackFriday implements Task {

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

        if (tiempoEspera.isZero()) {
            FormatoConsola.info("Comprobando si el popup de Black Friday está visible.");
            WebElementFacade elementoCerrar = botonCerrar.resolveFor(actor);
            if (!elementoCerrar.isCurrentlyVisible()) {
                FormatoConsola.info("El popup no está visible; se continúa con el escenario.");
                return;
            }

            FormatoConsola.exito("Popup de Black Friday encontrado.");
            cerrarYVerificar(actor, navegador, botonCerrar, elementoCerrar);
            return;
        }

        FormatoConsola.info("Esperando hasta " + tiempoEspera.toSeconds()
                + " segundos para detectar el popup de Black Friday.");
        WebElementFacade elementoCerrar;
        try {
            elementoCerrar = new WebDriverWait(navegador, tiempoEspera)
                    .pollingEvery(Duration.ofMillis(200))
                    .until(driver -> {
                        WebElementFacade elemento = botonCerrar.resolveFor(actor);
                        return elemento.isCurrentlyVisible() ? elemento : null;
                    });
        } catch (TimeoutException popupNoPresente) {
            FormatoConsola.advertencia("El popup no apareció durante la espera; se continúa con el escenario.");
            return;
        }

        FormatoConsola.exito("Popup de Black Friday encontrado.");
        cerrarYVerificar(actor, navegador, botonCerrar, elementoCerrar);
    }

    private void cerrarYVerificar(Actor actor, WebDriver navegador, Target botonCerrar,
                                  WebElementFacade elementoCerrar) {
        FormatoConsola.paso("Haciendo clic en el botón de cierre del popup.");
        try {
            elementoCerrar.click();
        } catch (WebDriverException error) {
            FormatoConsola.error("No se pudo hacer clic en el botón de cierre: " + error.getMessage());
            throw error;
        }

        FormatoConsola.info("Clic ejecutado; verificando que el popup se haya cerrado.");
        try {
            new WebDriverWait(navegador, Duration.ofSeconds(3))
                    .pollingEvery(Duration.ofMillis(200))
                    .until(driver -> !botonCerrar.resolveFor(actor).isCurrentlyVisible());
            FormatoConsola.exito("Cierre del popup confirmado: el botón ya no está visible.");
        } catch (TimeoutException cierreNoConfirmado) {
            FormatoConsola.error("El botón de cierre continúa visible después del clic.");
            throw new AssertionError("No se confirmó el cierre del popup de Black Friday.", cierreNoConfirmado);
        }
    }
}
