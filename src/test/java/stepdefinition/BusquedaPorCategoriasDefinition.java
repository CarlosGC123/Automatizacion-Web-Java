package stepdefinition;

import interaction.HoverSobreElemento;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.actors.OnlineCast;
import page.LaCuracaoPage;
import questions.ElementoEsVisible;
import task.clicks.DarClick;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.setTheStage;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class BusquedaPorCategoriasDefinition {


    @When("presiona la opcion Categorias")
    public void presionaLaOpcionCategorias() {
        //UTILIZAR EL TARGET "BOTON_CATEGORIAS"
        theActorInTheSpotlight().attemptsTo(DarClick.enElElemento(LaCuracaoPage.BOTON_CATEGORIAS));
    }

    @Then("se muestra el menu de Categorias")
    public void seMuestraElMenuDeCategorias() {
        //UTILIZAR EL TARGET "TITULO_MENU_CATEGORIAS"
        theActorInTheSpotlight().should(seeThat(ElementoEsVisible.EnElPage(LaCuracaoPage.TITULO_MENU_CATEGORIAS,20,3)));
    }

    @And("presiona la opcion {string}")
    public void presionaLaOpcion(String categoria) {
        //UTILIZAR EL TARGET "OPCION_CATEGORIA_ESTILO_DE_VIDA"
        //UTILIZAR EL TARGET "SeleccionarOpcionPorCategoria"
        theActorInTheSpotlight().attemptsTo(DarClick.enElElemento(LaCuracaoPage.SeleccionarOpcionPorCategoria(categoria)));
    }

    @Then("se muestra el título del listado de productos de la categoría {string}")
    public void seMuestraElTituloDelListadoDeProductosDeLaCategoria(String categoria) {
        //UTILIZAR EL TARGET "TITULO_CATEGORIA_ESTILO_DE_VIDA"
        //UTILIZAR EL TARGET "TituloPorCategoria"
        theActorInTheSpotlight().should(seeThat(ElementoEsVisible.EnElPage(LaCuracaoPage.TituloPorCategoria(categoria),20,3)));
    }

    @And("selecciona la subcategoría {string}-{string}")
    public void seleccionaLaSubcategoria(String categoria, String subcategoria) {
        //UTILIZAR EL TARGET "OPCION_SUB_CATEGORIA_LAPTOPS"
        //UTILIZAR EL TARGET "SeleccionarOpcionPorSubCategoria"
        theActorInTheSpotlight().attemptsTo(DarClick.enElElemento(LaCuracaoPage.SeleccionarOpcionPorSubCategoria(categoria,subcategoria)));

    }

    @Then("se muestra el titulo del listado de productos de la subcategoría {string}")
    public void seMuestraElTituloDelListadoDeProductosDeLaSubcategoria(String subcategoria) {
        theActorInTheSpotlight().should(seeThat(ElementoEsVisible.EnElPage(LaCuracaoPage.TituloPorCategoria(subcategoria),20,3)));
    }

    @When("se posiciona el cursor en la opcion {string}")
    public void sePosicionaElCursorEnLaOpcion(String categoria) {
        theActorInTheSpotlight().attemptsTo(
                HoverSobreElemento.sobre(
                        LaCuracaoPage
                                .SeleccionarOpcionPorCategoria(categoria)
                )
        );
    }

}
