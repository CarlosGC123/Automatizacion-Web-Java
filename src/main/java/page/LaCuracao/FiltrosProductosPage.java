package page.LaCuracao;

import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.pages.PageObject;
import org.openqa.selenium.By;

public class FiltrosProductosPage extends PageObject{

    public static Target ObtenerElementoMetodoEntrega(String opcion){
        return Target.the("Metodo de envio elegido : " + opcion).located(By.xpath("//ol[.//input[@type='checkbox']]//label[span[contains(text(),'"+opcion.toLowerCase()+"')]]"));
    }


    public static Target ObtenerElementoMetodoMarca(String marca) {
        return Target.the("Marca elegida : " + marca).located(By.xpath("//ol[.//input[@type='checkbox']]//label[span[contains(text(),'"+marca+"')]]"));
    }

    public static Target ObtenerElementoMetodoVendidoPor(String vendidoPor) {

        return Target.the("Marca elegida : " + vendidoPor).located(By.xpath("//ol[.//input[@type='radio']]//label[span[contains(text(),'"+vendidoPor+"')]]"));
    }

    public static Target ObtenerElementoMetodoTipo(String tipo) {
        return Target.the("Tipo de producto : " + tipo).located(By.xpath("//ol[.//input[@type='checkbox']]//label[span[contains(text(),'"+tipo+"')]]"));

    }

    public static Target ObtenerElementoMetodoTipoCarga(String tipoCarga) {
        return Target.the("Tipo de carga : " + tipoCarga).located(By.xpath("//ol[.//input[@type='checkbox']]//label[span[contains(text(),'"+tipoCarga+"')]]"));
    }

    public static Target ObtenerElementoMetodoProcesador(String procesador) {
        return Target.the("Tipo de procesador : " + procesador).located(By.xpath("//ol[.//input[@type='checkbox']]//label[span[contains(text(),'"+procesador+"')]]"));
    }

}
