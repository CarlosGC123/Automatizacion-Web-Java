package hooks;

import interaction.CerrarPopupBlackFriday;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeStep;
import net.serenitybdd.screenplay.Actor;
import util.FormatoConsola;

import java.time.Duration;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class PopupBlackFridayHook {

    private static final ThreadLocal<Boolean> primerStep = ThreadLocal.withInitial(() -> true);
    private static final ThreadLocal<Boolean> esperaInicialPendiente = ThreadLocal.withInitial(() -> true);

    @Before
    public void iniciarControlPopup() {
        primerStep.set(true);
        esperaInicialPendiente.set(true);
        FormatoConsola.info("Control del popup de Black Friday iniciado para el escenario.");
    }

    @BeforeStep
    public void cerrarPopupSiEstaPresente() {
        if (primerStep.get()) {
            primerStep.set(false);
            FormatoConsola.info("Control del popup omitido antes del primer step: el navegador aún se está iniciando.");
            return;
        }

        Actor actor = theActorInTheSpotlight();
        if (esperaInicialPendiente.get()) {
            FormatoConsola.paso("Buscando el popup antes del segundo step con una espera de hasta 5 segundos.");
            actor.attemptsTo(CerrarPopupBlackFriday.esperarHasta(Duration.ofSeconds(5)));
            esperaInicialPendiente.set(false);
            return;
        }

        FormatoConsola.info("Comprobación inmediata del popup antes del step actual.");
        actor.attemptsTo(CerrarPopupBlackFriday.siEstaVisible());
    }

    @After
    public void limpiarControlPopup() {
        FormatoConsola.info("Control del popup de Black Friday finalizado para el escenario.");
        primerStep.remove();
        esperaInicialPendiente.remove();
    }
}
