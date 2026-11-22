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
}
