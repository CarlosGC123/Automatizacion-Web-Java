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
    }

    @When("el usuario busca el producto {string}")
    public void usuarioBuscaUnProducto(String producto) {
        System.out.println("Usuario busca el producto");
        //UTILIZAR EL TARGET "LaCuracaoPage.CAMPO_BUSQUEDA"
    }

    @And("presiona el botón de buscar")
    public void presionaElBotonBucar() {
        System.out.println("Usuario presion el icono de buscar");
        //UTILIZAR EL TARGET "LaCuracaoPage.BOTON_BUSCAR"
    }

    @And("selecciona la imagen del primer producto de la lista")
    public void seleccionarElPrimerProductodeLaLista(){
        System.out.println("Usuario seleciona el primer producto de la lista");
        //UTILIZAR EL TARGET "LaCuracaoPage.RESULTADO_PRIMERA_POSICION"
    }

    @And("presiona el botón Agregar al carrito")
    public void presionarBotonAgregarCarrito(){
        System.out.println("Usuario agregar al carrito de compras");
        //UTILIZAR EL TARGET "LaCuracaoPage.BOTON_AGREGAR_CARRITO"
    }

    @When("incrementa la cantidad del producto hasta {string}")
    public void elUsuarioIncrementaLaCantidadDelProductoA(String arg0, String arg1) {
        //UTILIZAR EL TARGET "LaCuracaoPage.BOTON_INCREMENTAR_CANTIDAD"
    }

    @Then("se muestra el mensaje de Tu producto ha sido añadido al carrito")
    public void validarMensajeParaAgregarCarrito(){
        System.out.println("Se muestra mensaje de Login");
        //UTILIZAR EL TARGET "LaCuracaoPage.MENSAJE_EXITO_PRODUCTO_AGREGADO"
    }
}
