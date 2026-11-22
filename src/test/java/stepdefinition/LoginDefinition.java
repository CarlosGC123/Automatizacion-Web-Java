package stepdefinition;

import interaction.CargarPaginaPrincipal;
import interaction.LoginCuracao;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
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
        String entorno=EnvironmentSpecificConfiguration.from(environmentVariables).getProperty("loginurl");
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
        String entorno=EnvironmentSpecificConfiguration.from(environmentVariables).getProperty("baseurl");
        FormatoConsola.banner("ENTORNO DE PRUEBA : " + entorno);
        theActorCalled(actor.getName()).wasAbleTo(
                CargarPaginaPrincipal.EnLaUrl(
                        navegador,
                        entorno,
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
    public void usuarioIngresaCorreoElectronico(){
        theActorInTheSpotlight().attemptsTo(EscribeTexto.enElElemento(LoginPage.CAMPO_CORREO, ObtenerCredenciales.CorreoElectronico()));
    }

    @When("usuario ingresa password")
    public void usuarioIngresaPassword(){
        theActorInTheSpotlight().attemptsTo(EscribeTexto.enElElemento(LoginPage.CAMPO_PASSWORD, ObtenerCredenciales.Password()));
    }

    @And("usuario presiona el boton de iniciar sesion")
    public void usuarioPresionaElBotonDeIniciarSesion() {
        theActorInTheSpotlight().attemptsTo(DarClick.enElElemento(LoginPage.BOTON_INGRESAR));
    }

    @Then("valido el Login correcto a La Curacao")
    public void validoElLoginCorrectoALaCuracao() {
        theActorInTheSpotlight().should(
                seeThat(ElementoEsVisible.EnElPage(LoginPage.RESUMEN, 20, 3)));
    }


    @Given("el usuario ingresa e iniciar sesion en La Curacao")
    public void elUsuarioIngresaEIniciarSesionEnLaCuracao() {
        theActorCalled(actor.getName()).wasAbleTo(
                CargarPaginaPrincipal.EnLaUrl(
                        navegador,
                        EnvironmentSpecificConfiguration.from(environmentVariables).getProperty("loginurl"),
                        LaCuracaoPage.CAMPO_BUSQUEDA,
                        2,
                        1
                )
        );
        theActorInTheSpotlight().attemptsTo(LoginCuracao.conCredenciales());
    }

    @And("valido el titulo Mis datos de la cuenta")
    public void validoElTituloMisDatosDeLaCuenta() {
        theActorInTheSpotlight().should(
                seeThat(ElementoEsVisible.EnElPage(LoginPage.MIS_DATOS, 20, 3)));
    }

    @And("presiona en la opcion Mis Datos")
    public void darClicEnElBotonEditar() {
        theActorInTheSpotlight().attemptsTo(DarClick.enElElemento(LoginPage.OPCION_MIS_DATOS));
    }


    @Then("se visualiza la informacion de la cuenta del usuario")
    public void seVisualizaLaInformacionDeLaCuentaDelUsuario() {
        theActorInTheSpotlight().should(
                seeThat(ElementoEsVisible.EnElPage(LoginPage.INFORMACION_DE_MI_CUENTA, 20, 3)));
    }

    @And("presiona en la opcion Mi libreta de direcciones")
    public void presionaEnLaOpcionMiLibretaDeDirecciones() {
        theActorInTheSpotlight().attemptsTo(DarClick.enElElemento(LoginPage.OPCION_MI_LIBRETA_DE_DIRECCIONES));
    }

    @Then("se visualiza la informacion de direcciones del usuario")
    public void seVisualizaLaInformacionDeDireccionesDelUsuario() {
        theActorInTheSpotlight().should(
                seeThat(ElementoEsVisible.EnElPage(LoginPage.INFORMACION_DIRECCION, 20, 3)));
    }

    @And("presiona en la opcion Mis pedidos")
    public void presionaEnLaOpcionMisPedidos() {
        theActorInTheSpotlight().attemptsTo(DarClick.enElElemento(LoginPage.OPCION_MIS_PEDIDOS));
    }

    @Then("se visualiza la informacion de los pedidos del usuario")
    public void seVisualizaLaInformacionDeLosPedidosDelUsuario() {
        theActorInTheSpotlight().should(
                seeThat(ElementoEsVisible.EnElPage(LoginPage.INFORMACION_PEDIDOS, 20, 3)));
    }
}