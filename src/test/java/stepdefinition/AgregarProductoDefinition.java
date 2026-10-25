package stepdefinition;

import interaction.CargarPaginaPrincipal;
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
import page.LaCuracaoPage;
import page.YoutubePage;
import util.FormatoConsola;

import static net.serenitybdd.screenplay.actors.OnStage.*;

public class AgregarProductoDefinition {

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
        String entorno= EnvironmentSpecificConfiguration.from(environmentVariables).getProperty("baseurl");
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

    @When("el usuario busca el producto {string}")
    public void usuarioBuscaUnProducto(String producto) {
        System.out.println("Usuario busca el producto");
        //UTILIZAR EL TARGET "LaCuracaoPage.CBOX_PRODUCTO
    }

    @And("presiona el ícono de buscar")
    public void presionaElIconoBucar() {
        System.out.println("Usuario presion el icono de buscar");
    }

    @And("selecciona la imagen del primer producto de la lista")
    public void seleccionarElPrimerProductodeLaLista(){
        System.out.println("Usuario seleciona el primer producto de la lista");
    }

    @Then("se muestra la opcion agregar al carrito")
    public void mostrarDetalleDelProducto(){
        System.out.println("Se muestra el detalle del producto");
    }

    @And("presiona el botón Agregar al carrito")
    public void presionarBotonAgregarCarrito(){
        System.out.println("Usuario agregar al carrito de compras");
    }

    @Then("se muestra el mensaje de Tu producto ha sido añadido al carrito")
    public void validarMensajeParaAgregarCarrito(){
        System.out.println("Se muestra mensaje de Login");
    }









}
