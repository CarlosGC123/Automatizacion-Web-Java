package interaction;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import org.openqa.selenium.JavascriptExecutor;
import page.LaCuracao.FiltrosProductosPage;
import page.LaCuracao.LoginPage;
import questions.ElementoEsVisible;
import task.EscribeTexto;
import task.clicks.DarClick;
import util.ObtenerCredenciales;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;

public class LoginCuracao implements Task {

    public static LoginCuracao ConCredenciales(){
        return new LoginCuracao();
    }

    @Override
    public <T extends Actor> void performAs(T actor){

        actor.attemptsTo(
                EscribeTexto.enElElemento(LoginPage.CAMPO_CORREO, ObtenerCredenciales.CorreoElectronico()),
                EscribeTexto.enElElemento(LoginPage.CAMPO_PASSWORD, ObtenerCredenciales.Password()),
                DarClick.enElElemento(LoginPage.BOTON_INGRESAR)
        );

        actor.should(seeThat(ElementoEsVisible.EnElPage(LoginPage.RESUMEN, 10, 3)));
    }


}
