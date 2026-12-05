package stepdefinition;


import io.cucumber.java.en.And;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.JavascriptExecutor;
import page.LaCuracao.FiltrosProductosPage;
import questions.ElementoEsVisible;
import task.clicks.DarClick;
import util.FormatoConsola;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class FiltrosDefinition {

    @When("selecciono el metodo de entrega {string}")
    public void SeleccionoMetodoEntrega(String metodo){
        theActorInTheSpotlight().attemptsTo(DarClick.enElElemento(FiltrosProductosPage.ObtenerElementoMetodoEntrega(metodo)));
        //AGREGAR UNA FUNCIONALIDAD QUE CONTROLE QUE SÍ SE HAYA DADO CLICK (CASOS EXCEPCIONALES DE INTERMITENCIA)
        // EN EL CASO QUE NO SE DE CLICK, tomemos como ejemplo esto:
        FormatoConsola.advertencia("NO SE APRETÓ EL RADIO BUTON DE FILTRO DE ENTREGA");

    }

    @And("selecciono la marca {string}")
    public void seleccionoLaMarca(String marca) {
        if (marca == null || marca.trim().isEmpty()) {
            FormatoConsola.tabla("Marca", "NO APLICA");
            return;
        }
        FormatoConsola.info("Aplicando filtro 'Marca': " + marca);
        theActorInTheSpotlight().should(
                seeThat(
                        ElementoEsVisible.EnElPage(
                                FiltrosProductosPage.ObtenerElementoMetodoMarca(marca),
                                20,
                                1
                        )
                )
        );
        theActorInTheSpotlight().attemptsTo(DarClick.enElElemento(FiltrosProductosPage.ObtenerElementoMetodoMarca(marca)));
    }

    @And("selecciono el vendedor {string}")
    public void seleccionoElVendedor(String vendidoPor) {
        if (vendidoPor == null || vendidoPor.trim().isEmpty()) {
            FormatoConsola.tabla("Vendido Por", "NO APLICA");
            return;
        }
        FormatoConsola.info("Aplicando filtro 'Vendido Por': " + vendidoPor);
        theActorInTheSpotlight().should(
                seeThat(
                        ElementoEsVisible.EnElPage(
                                FiltrosProductosPage.ObtenerElementoMetodoVendidoPor(vendidoPor),
                                20,
                                1
                        )
                )
        );
        theActorInTheSpotlight().attemptsTo(DarClick.enElElemento(FiltrosProductosPage.ObtenerElementoMetodoVendidoPor(vendidoPor)));
    }

    @And("selecciono el procesador {string}")
    public void seleccionoElProcesador(String procesador) {
        if(procesador == null || procesador.trim().isEmpty()) {
            FormatoConsola.advertencia(
                    "No se aplicará el filtro Procesador porque no fue informado en el escenario."
            );
            return;
        }
        FormatoConsola.info("Aplicando filtro 'Procesador': " + procesador);
        theActorInTheSpotlight().should(
                seeThat(
                        ElementoEsVisible.EnElPage(
                                FiltrosProductosPage.ObtenerElementoMetodoProcesador(procesador),
                                20,
                                1
                        )
                )
        );
        theActorInTheSpotlight().attemptsTo(DarClick.enElElemento(FiltrosProductosPage.ObtenerElementoMetodoProcesador(procesador)));

    }

    @And("selecciono el Tipo de producto {string}")
    public void seleccionoElTipoDeProducto(String tipoProducto) {
        if(tipoProducto == null || tipoProducto.trim().isEmpty()) {
            FormatoConsola.advertencia(
                    "No se aplicará el filtro Tipo de producto porque no fue informado en el escenario."
            );
            return;
        }
        FormatoConsola.info("Aplicando filtro 'Tipo de producto': " + tipoProducto);
        theActorInTheSpotlight().should(
                seeThat(
                        ElementoEsVisible.EnElPage(
                                FiltrosProductosPage.ObtenerElementoMetodoTipo(tipoProducto),
                                20,
                                1
                        )
                )
        );
        theActorInTheSpotlight().attemptsTo(DarClick.enElElemento(FiltrosProductosPage.ObtenerElementoMetodoTipo(tipoProducto)));

    }

    @And("selecciono el Tipo de carga {string}")
    public void seleccionoElTipoDeCarga(String tipoDeCarga) {
        if(tipoDeCarga == null || tipoDeCarga.trim().isEmpty()) {
            FormatoConsola.advertencia(
                    "No se aplicará el filtro Tipo de carga porque no fue informado en el escenario."
            );
            return;
        }
        FormatoConsola.info("Aplicando filtro 'Tipo de carga': " + tipoDeCarga);
        theActorInTheSpotlight().should(
                seeThat(
                        ElementoEsVisible.EnElPage(
                                FiltrosProductosPage.ObtenerElementoMetodoTipoCarga(tipoDeCarga),
                                20,
                                1
                        )
                )
        );
        theActorInTheSpotlight().attemptsTo(DarClick.enElElemento(FiltrosProductosPage.ObtenerElementoMetodoTipoCarga(tipoDeCarga)));

    }
}
