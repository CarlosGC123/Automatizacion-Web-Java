package stepdefinition;

import interaction.CargarPaginaPrincipal;
import interaction.LoginCuracao;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.core.environment.EnvironmentSpecificConfiguration;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.thucydides.core.annotations.Managed;
import net.thucydides.core.annotations.Steps;
import net.thucydides.core.util.EnvironmentVariables;
import org.openqa.selenium.WebDriver;
import page.LaCuracao.LaCuracaoPage;
import page.LaCuracao.LoginPage;
import page.YoutubePage;
import questions.ElementoEsVisible;
import task.EscribeTexto;
import task.clicks.DarClick;
import util.FormatoConsola;
import util.ObtenerCredenciales;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.*;

public class LoginDefinition {

    @Managed
    WebDriver navegador;

    @Steps(shared = true)
    Actor actor = Actor.named("Usuario");

    @Before
    public void configuracionInicial() {
        setTheStage(new OnlineCast());
    }

    private static EnvironmentVariables environmentVariables;
    @Given("el usuario ingresa a la página de La Curacao")
    public void UsuarioIngresaAlaPaginaLaCuracao() {
        String entorno=EnvironmentSpecificConfiguration.from(environmentVariables).getProperty("baseurl");
        FormatoConsola.banner("ENTORNO DE PRUEBA : " + entorno);
        theActorCalled(actor.getName()).wasAbleTo(
                CargarPaginaPrincipal.EnLaUrl(
                        navegador,
                        entorno,
                        LaCuracaoPage.CAMPO_BUSQUEDA,
                        2,
                        1
                )
        );
    }
    @Given("usuario ingresa a la pagina de Youtube")
    public void UsuarioIngresaPaginaYoutube() {
        theActorCalled(actor.getName()).wasAbleTo(
                CargarPaginaPrincipal.EnLaUrl(
                        navegador,
                        EnvironmentSpecificConfiguration.from(environmentVariables).getProperty("baseurl"),
                        YoutubePage.CAMPO_BUSQUEDA,
                        2,
                        1
                )
        );
    }

    @When("usuario busca el video {string}")
    public void usuarioBuscaUnVideo(String video) {
        theActorInTheSpotlight().attemptsTo(EscribeTexto.enElElemento(YoutubePage.CAMPO_BUSQUEDA,video));
    }

    @When("presiono el boton buscar")
    public void PresionoBuscar(){
        theActorInTheSpotlight().attemptsTo(DarClick.enElElemento(YoutubePage.BOTON_BUSCAR));
    }

    @Then("valido resultados encontrados")
    public void validoResultadosEncontrados() {
        theActorInTheSpotlight().should(
                seeThat(ElementoEsVisible.EnElPage(YoutubePage.RESULTADOS_CONTENEDOR_COMPLETO, 20, 3)),
                seeThat(ElementoEsVisible.EnElPage(YoutubePage.RESULTADO_PRIMERA_POSICION, 20, 3)));
    }

    @When("usuario ingresa su correo electronico")
    public void UsuarioIngresaCorreo(){
        theActorInTheSpotlight().attemptsTo(EscribeTexto.enElElemento(LoginPage.CAMPO_CORREO, ObtenerCredenciales.CorreoElectronico()));
    }

    @When("usuario ingresa su password")
    public void UsuarioIngresaPassword(){
        theActorInTheSpotlight().attemptsTo(EscribeTexto.enElElemento(LoginPage.CAMPO_PASSWORD, ObtenerCredenciales.Password()));
    }

    @Then("valido el Login correcto a La Curacao")
    public void ValidoLoginCorrecto(){
        theActorInTheSpotlight().should(
                seeThat(ElementoEsVisible.EnElPage(LoginPage.RESUMEN, 20, 3)));
    }

    @Given("usuario ingresa e iniciar sesion en la Curacao")
    public void usuarioIngresaEIniciarSesionEnLaCuracao() {
        theActorCalled(actor.getName()).wasAbleTo(
                CargarPaginaPrincipal.EnLaUrl(
                        navegador,
                        EnvironmentSpecificConfiguration.from(environmentVariables).getProperty("baseurl"),
                        LaCuracaoPage.CAMPO_BUSQUEDA,
                        2,
                        1
                )
        );

        theActorInTheSpotlight().attemptsTo(LoginCuracao.ConCredenciales());
    }
}