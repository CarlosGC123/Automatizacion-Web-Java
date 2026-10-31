package stepdefinition;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class BusquedaPorCategoriasDefinition {
    @Given("el usuario ingresa a la página de La Curacao")
    public void UsuarioIngresaAlaPaginaLaCuracao() {

    }

    @When("el usuario visualiza la opcion Categorias")
    public void elUsuarioVisualizaLaOpcionCategorias() {
        //UTILIZAR EL TARGET "BOTON_CATEGORIAS"
    }

    @And("presiona la opcion Categorias")
    public void presionaLaOpcionCategorias() {
        //UTILIZAR EL TARGET "BOTON_CATEGORIAS"
    }

    @Then("se muestra el menu de Categorias")
    public void seMuestraElMenuDeCategorias() {
        //UTILIZAR EL TARGET "TITULO_MENU_CATEGORIAS"
    }

    @And("presiona la opcion {string}")
    public void presionaLaOpcion(String arg0, String arg1) {
        //UTILIZAR EL TARGET "OPCION_CATEGORIA_ESTILO_DE_VIDA"
        //UTILIZAR EL TARGET "SeleccionarOpcionPorCategoria"
    }

    @Then("se muestra el título del listado de productos de la categoría {string}")
    public void seMuestraElTituloDelListadoDeProductosDeLaCategoria(String categoria) {
        //UTILIZAR EL TARGET "TITULO_CATEGORIA_ESTILO_DE_VIDA"
        //UTILIZAR EL TARGET "TituloPorCategoria"
    }

    @And("selecciona la subcategoría {string}")
    public void seleccionaLaSubcategoria(String subcategoria) {
        //UTILIZAR EL TARGET "OPCION_SUB_CATEGORIA_LAPTOPS"
        //UTILIZAR EL TARGET "SeleccionarOpcionPorSubCategoria"
    }
}
