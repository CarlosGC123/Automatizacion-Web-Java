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
}
