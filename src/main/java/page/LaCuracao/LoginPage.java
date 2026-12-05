package page.LaCuracao;

import net.serenitybdd.screenplay.targets.Target;
import net.thucydides.core.pages.PageObject;
import org.openqa.selenium.By;

public class LoginPage extends PageObject {

    public static final Target CAMPO_CORREO = Target.the("Campo para ingresar correo electronico")
            .located(By.xpath("//input[@id='email']"));
    public static final Target CAMPO_PASSWORD = Target.the("Campo para ingresar password")
            .located(By.xpath("//input[@id='password']"));
    public static final Target BOTON_INGRESAR = Target.the("Boton para ingresar al sistema")
            .located(By.xpath("//div[@class='primary']//button[@type='submit']"));
    public static final Target RESUMEN = Target.the("Resumen de la cuenta")
            .located(By.xpath("//*[@data-ui-id='page-title-wrapper']"));
    public static final Target MIS_DATOS = Target.the("Mis datos de la cuenta")
            .located(By.xpath("//div[@class='block-title']//strong[text()='Mis datos']"));
    public static final Target BOTON_EDITAR = Target.the("Boton para editar los datos de la cuenta")
            .located(By.xpath("//div[@class='box box-information']//a[@class='action border']"));
    public static final Target OPCION_MIS_DATOS = Target.the("Opcion mis datos")
            .located(By.xpath("//li[@class='nav item customer-account-navigation-account-edit-link']//a"));
    public static final Target OPCION_MI_LIBRETA_DE_DIRECCIONES = Target.the("Opcion mi libreta de direcciones")
            .located(By.xpath("//li[@class='nav item customer-account-navigation-address-link']//a"));
    public static final Target OPCION_MIS_PEDIDOS = Target.the("Opcion mis pedidos")
            .located(By.xpath("//li[@class='nav item customer-account-navigation-orders-link']//a"));
    public static final Target INFORMACION_DE_MI_CUENTA = Target.the("Informacion de mi cuenta")
            .located(By.xpath("//span[@data-ui-id='page-title-wrapper']"));
    public static final Target INFORMACION_DIRECCION = Target.the("Informacion de mi direccion")
            .located(By.xpath("//span[@data-ui-id='page-title-wrapper']"));
    public static final Target INFORMACION_PEDIDOS = Target.the("Informacion de mis pedidos")
            .located(By.xpath("//span[@data-ui-id='page-title-wrapper']"));

}
