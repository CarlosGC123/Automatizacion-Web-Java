package stepdefinition;


import io.cucumber.java.en.When;
import page.LaCuracao.FiltrosProductosPage;
import task.clicks.DarClick;
import util.FormatoConsola;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class FiltrosDefinition {

    @When("selecciono el metodo de entrega {string}")
    public void SeleccionoMetodoEntrega(String metodo){
        theActorInTheSpotlight().attemptsTo(DarClick.enElElemento(FiltrosProductosPage.ObtenerElementoMetodoEntrega(metodo)));
        //AGREGAR UNA FUNCIONALIDAD QUE CONTROLE QUE SÍ SE HAYA DADO CLICK (CASOS EXCEPCIONALES DE INTERMITENCIA)
        // EN EL CASO QUE NO SE DE CLICK, tomemos como ejemplo esto:
        FormatoConsola.advertencia("NO SE APRETÓ EL RADIO BUTON DE FILTRO DE ENTREGA");

    }

}
