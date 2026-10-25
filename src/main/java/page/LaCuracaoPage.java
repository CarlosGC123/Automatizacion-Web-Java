package page;

import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.pages.PageObject;
import org.openqa.selenium.By;

public class LaCuracaoPage extends PageObject {
    public static final Target CAMPO_BUSQUEDA = Target.the("").located(By.xpath(""));
    public static final Target BOTON_BUSCAR = Target.the("").located(By.xpath(""));
    public static final Target RESULTADOS_CONTENEDOR_COMPLETO = Target.the("").located(By.xpath(""));
    public static final Target RESULTADO_PRIMERA_POSICION = Target.the("").located(By.xpath(""));

}
