package hooks;

import interaction.CerrarPopupBlackFriday;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.BeforeStep;
import net.serenitybdd.screenplay.Actor;

import java.time.Duration;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class PopupBlackFridayHook {

    private static final ThreadLocal<Boolean> primerStep = ThreadLocal.withInitial(() -> true);
    private static final ThreadLocal<Boolean> esperaInicialPendiente = ThreadLocal.withInitial(() -> true);

    @Before
    public void iniciarControlPopup() {
        primerStep.set(true);
        esperaInicialPendiente.set(true);
    }

    @BeforeStep
    public void cerrarPopupSiEstaPresente() {
        if (primerStep.get()) {
            primerStep.set(false);
            return;
        }

        Actor actor = theActorInTheSpotlight();
        if (esperaInicialPendiente.get()) {
            actor.attemptsTo(CerrarPopupBlackFriday.esperarHasta(Duration.ofSeconds(5)));
            esperaInicialPendiente.set(false);
            return;
        }

        actor.attemptsTo(CerrarPopupBlackFriday.siEstaVisible());
    }

    @After
    public void limpiarControlPopup() {
        primerStep.remove();
        esperaInicialPendiente.remove();
    }
}
