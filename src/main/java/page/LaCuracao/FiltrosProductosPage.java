package page.LaCuracao;

import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.pages.PageObject;
import org.openqa.selenium.By;

public class FiltrosProductosPage extends PageObject{

    public static Target ObtenerElementoMetodoEntrega(String opcion){
        return Target.the("Metodo de envio elegido : " + opcion).located(By.xpath("//ol[.//input[@type='checkbox']]//label[span[contains(text(),'"+opcion.toLowerCase()+"')]]"));
    }




}
