package page;

import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.pages.PageObject;
import org.openqa.selenium.By;

public class LaCuracaoPage extends PageObject {

    public static final Target CAMPO_BUSQUEDA = Target.the("").located(By.xpath(""));
    public static final Target BOTON_BUSCAR = Target.the("").located(By.xpath(""));
    public static final Target RESULTADOS_CONTENEDOR_COMPLETO = Target.the("").located(By.xpath(""));
    public static final Target RESULTADO_PRIMERA_POSICION = Target.the("").located(By.xpath(""));

    public static final Target BTN_ANADIR_CARRITO_LAPTOP_LENOVO_IDEAPAD = Target.the("Boton para añadir carrito de una Laptop Lenovo Ideapad")
            .located(By.xpath("//div[@class='product details product-item-details'][.//strong[.//*[contains(text(),'Laptop Lenovo Ideapad Slim 3 15.6')]]]//button"));

    public Target BotonAnadirCarritoSegunModelo(String nombre_modelo){
        return Target.the("Boton para añadir carrito del producto con nombre " + nombre_modelo).
                located(By.xpath("//div[@class='product details product-item-details'][.//strong[.//*[contains(text(),'"+nombre_modelo+"')]]]//button"));
    }

}
