package stepdefinition;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import page.LaCuracao.LaCuracaoPage;
import questions.ElementoEsVisible;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class PaginaPrincipalDefinition {
    @Then("se muestra el logo de La Curacao")
    public void seMuestraElLogoDeLaCuracao() {
        theActorInTheSpotlight().should(
                seeThat(ElementoEsVisible.EnElPage(LaCuracaoPage.LOGO_CURACAO, 20, 3)));
    }

    @And("se muestra el buscador de productos")
    public void seMuestraElBuscadorDeProductos() {
        theActorInTheSpotlight().should(
                seeThat(ElementoEsVisible.EnElPage(LaCuracaoPage.CAMPO_BUSQUEDA, 20, 3)));
    }

    @And("se muestra la opcion Sigue tu pedido")
    public void seMuestraLaOpcionSigueTuPedido() {
        theActorInTheSpotlight().should(
                seeThat(ElementoEsVisible.EnElPage(LaCuracaoPage.OPCION_SIGUE_TU_PEDIDO, 20, 3)));

    }

    @And("se muestra la opcion Mi cuenta")
    public void seMuestraLaOpcionMiCuenta() {
        theActorInTheSpotlight().should(
                seeThat(ElementoEsVisible.EnElPage(LaCuracaoPage.OPCION_MI_CUENTA, 20, 3)));
    }

    @And("se muestra la opcion Categorias")
    public void seMuestraLaOpcionCategorias() {
        theActorInTheSpotlight().should(
                seeThat(ElementoEsVisible.EnElPage(LaCuracaoPage.OPCION_CATEGORIAS, 20, 3)));

    }

    @And("se muestra la opcion Ingresa tu ubicacion")
    public void seMuestraLaOpcionIngresaTuUbicacion() {
        theActorInTheSpotlight().should(
                seeThat(ElementoEsVisible.EnElPage(LaCuracaoPage.OPCION_INGRESA_TU_UBICACION, 20, 3)));

    }


    @And("se muestra el Lo último en tecnología")
    public void seMuestraElLoUltimoEnTecnologia() {
        theActorInTheSpotlight().should(
                seeThat(ElementoEsVisible.EnElPage(LaCuracaoPage.SECCION_LO_ULTIMO_TECNOLOGIA, 20, 3)));

    }

    @And("se muestra el titulo Renueva tu casa")
    public void seMuestraElTituloRenuevaTuCasa() {
        theActorInTheSpotlight().should(
                seeThat(ElementoEsVisible.EnElPage(LaCuracaoPage.SECCION_RENUEVA_TU_CASA, 20, 3)));

    }

    @And("se muestra la opcion Libro de Reclamaciones")
    public void seMuestraLaOpcionLibroDeReclamaciones() {
        theActorInTheSpotlight().should(
                seeThat(ElementoEsVisible.EnElPage(LaCuracaoPage.CAMPO_LIBRO_DE_RECLAMACIONES, 20, 3)));

    }

    @And("se muestra la razon social")
    public void seMuestraLaRazonSocial() {
        theActorInTheSpotlight().should(
                seeThat(ElementoEsVisible.EnElPage(LaCuracaoPage.CAMPO_RAZON_SOCIAL, 20, 3)));

    }
}
