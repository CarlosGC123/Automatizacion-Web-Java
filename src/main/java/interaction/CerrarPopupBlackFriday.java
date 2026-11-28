package interaction;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;

import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.core.pages.WebElementFacade;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import page.LaCuracao.LaCuracaoPage;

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
        WebElementFacade elementoCerrar;

        if (tiempoEspera.isZero()) {
            elementoCerrar = botonCerrar.resolveFor(actor);
            if (elementoCerrar.isCurrentlyVisible()) {
                elementoCerrar.click();
            }
            return;
        }

        WebDriver navegador = BrowseTheWeb.as(actor).getDriver();
        try {
            elementoCerrar = new WebDriverWait(navegador, tiempoEspera)
                    .pollingEvery(Duration.ofMillis(200))
                    .until(driver -> {
                        WebElementFacade elemento = botonCerrar.resolveFor(actor);
                        return elemento.isCurrentlyVisible() ? elemento : null;
                    });
        } catch (TimeoutException popupNoPresente) {
            return;
        }

        elementoCerrar.click();
    }
}
