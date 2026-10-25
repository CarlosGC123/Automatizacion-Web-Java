package util;

import io.cucumber.java.Before;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.thucydides.core.annotations.Managed;
import net.thucydides.core.annotations.Steps;
import net.thucydides.core.util.EnvironmentVariables;
import org.openqa.selenium.WebDriver;

import static net.serenitybdd.screenplay.actors.OnStage.setTheStage;

public class PaginaPrincipal {
    @Managed
    WebDriver navegador;

    @Steps(shared = true)
    Actor actor = Actor.named("Usuario");

    @Before
    public void configuracionInicial() {
        setTheStage(new OnlineCast());
    }

    private static EnvironmentVariables environmentVariables;

}
