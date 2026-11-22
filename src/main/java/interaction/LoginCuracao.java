package interaction;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import task.EscribeTexto;
import task.clicks.DarClick;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;

public class LoginCuracao implements Task {


    public static LoginCuracao conCredenciales() {
        return new LoginCuracao();
    }

    @Override
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                EscribeTexto.enElElemento(page.LaCuracao.LoginPage.CAMPO_CORREO, util.ObtenerCredenciales.CorreoElectronico()),
                EscribeTexto.enElElemento(page.LaCuracao.LoginPage.CAMPO_PASSWORD, util.ObtenerCredenciales.Password()),
                DarClick.enElElemento(page.LaCuracao.LoginPage.BOTON_INGRESAR)
        );
        actor.should(seeThat(questions.ElementoEsVisible.EnElPage(page.LaCuracao.LoginPage.RESUMEN, 20, 3)));
    }

    @Override
    public Performable then(Performable nextPerformable) {
        return Task.super.then(nextPerformable);
    }
}
