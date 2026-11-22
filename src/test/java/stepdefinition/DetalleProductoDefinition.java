package stepdefinition;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import page.LaCuracao.LaCuracaoPage;
import questions.ElementoEsVisible;


import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class DetalleProductoDefinition {

    @Then("se muestra el nombre del producto {string}")
    public void seMuestraElNombreDelProducto(String nombre) {
        theActorInTheSpotlight().should(
                seeThat(ElementoEsVisible.EnElPage(LaCuracaoPage.TituloPrincipalPorProducto(nombre), 20, 3)));

    }

    @And("se muestra la {string} del producto")
    public void seMuestraLaDelProducto(String marca) {
        theActorInTheSpotlight().should(
                seeThat(ElementoEsVisible.EnElPage(LaCuracaoPage.MarcaPorProducto(marca), 20, 3)));

    }

    @And("se muestra el codigo de {string} del producto")
    public void seMuestraElCodigoDeDelProducto(String serie) {
        theActorInTheSpotlight().should(
                seeThat(ElementoEsVisible.EnElPage(LaCuracaoPage.SeriePorProducto(serie),20,3)));
    }

    @And("se muestra el {string} del producto")
    public void seMuestraElDelProducto(String precio) {
        theActorInTheSpotlight().should(
                seeThat(ElementoEsVisible.EnElPage(LaCuracaoPage.PrecioPorProducto(precio),20,3)));
    }

    @And("se muestra la opcion Disponible a envio a domicilio")
    public void seMuestraLaOpcionDisponibleAEnvioADomicilio() {
        theActorInTheSpotlight().should(
                seeThat(ElementoEsVisible.EnElPage(LaCuracaoPage.OPCION_DISPONIBLE_ENVIO_A_DOMICILIO,20,3)));

    }

    @And("se muestra la opcion Disponible retiro en tienda y locker")
    public void seMuestraLaOpcionDisponibleRetiroEnTiendaYLocker() {
        theActorInTheSpotlight().should(
                seeThat(ElementoEsVisible.EnElPage(LaCuracaoPage.OPCION_DISPONIBLE_RETIRO_TIENDA_LOCKERS,20,3)));

    }

    @And("se muestra especificaciones tecnicas del producto")
    public void seMuestraEspecificacionesTecnicasDelProducto() {
        theActorInTheSpotlight().should(
                seeThat(ElementoEsVisible.EnElPage(LaCuracaoPage.OPCION_ESPECIFICACIONES,20,3)));

    }


}
