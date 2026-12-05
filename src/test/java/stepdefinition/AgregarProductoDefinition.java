package stepdefinition;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import page.LaCuracao.LaCuracaoPage;
import questions.ElementoEsVisible;
import task.EscribeTexto;
import task.clicks.DarClick;
import util.FormatoConsola;


import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class AgregarProductoDefinition {

    @When("el usuario busca el producto {string}")
    public void usuarioBuscaUnProducto(String producto) throws InterruptedException {
        //Thread.sleep(3000000);
        //UTILIZAR EL TARGET "LaCuracaoPage.CAMPO_BUSQUEDA"
        theActorInTheSpotlight().attemptsTo(EscribeTexto.enElElemento(LaCuracaoPage.CAMPO_BUSQUEDA, producto));
        FormatoConsola.exito("SE SELECCIONÓ EL PRODUCTO :" + producto );
    }

    @And("presiona el botón de buscar")
    public void presionaElBotonBucar() {
        System.out.println("Usuario presion el icono de buscar");
        //UTILIZAR EL TARGET "LaCuracaoPage.BOTON_BUSCAR"
        theActorInTheSpotlight().attemptsTo(DarClick.enElElemento(LaCuracaoPage.BOTON_BUSCAR));
    }

    @And("selecciona la imagen del {string}")
    public void seleccionaLaImagenDel(String nombreProducto) {
        System.out.println("Usuario seleciona la imagen del producto");
        //UTILIZAR EL TARGET "LaCuracaoPage.RESULTADO_PRIMERA_POSICION"
        theActorInTheSpotlight().attemptsTo(DarClick.enElElemento(LaCuracaoPage.SeleccionarImagendelProduct(nombreProducto)));
    }

    @And("ingresamos la cantidad del {string}")
    public void elUsuarioIncrementaLaCantidadDelProducto(String cantidad) {
        //UTILIZAR EL TARGET "LaCuracaoPage.BOTON_INCREMENTAR_CANTIDAD"
        theActorInTheSpotlight().attemptsTo(EscribeTexto.enElElemento(LaCuracaoPage.CAMPO_INGRESAR_CANTIDAD, cantidad));
    }

    @And("presiona el botón Agregar al carrito")
    public void presionarBotonAgregarCarrito() {
        System.out.println("Usuario agregar al carrito de compras");
        //UTILIZAR EL TARGET "LaCuracaoPage.BOTON_AGREGAR_CARRITO"
        theActorInTheSpotlight().attemptsTo(DarClick.enElElemento(LaCuracaoPage.BOTON_AGREGAR_CARRITO));
    }

    @Then("se muestra el mensaje de Tu producto ha sido añadido al carrito")
    public void validarMensajeParaAgregarCarrito() {
        try{
        theActorInTheSpotlight().should(
                seeThat(ElementoEsVisible.EnElPage(LaCuracaoPage.MENSAJE_EXITO_PRODUCTO_AGREGADO, 20, 3)));
        } catch (Exception e)
        {
            FormatoConsola.error("NO SE AGREGÓ EL PRODUCTO AL CARRITO");
            throw new AssertionError("Mensaje de error: " + e);
        }
    }
}
