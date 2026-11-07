package interaction;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.interactions.Actions;
import questions.ElementoEsVisible;
import util.FormatoConsola;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;

public class HoverSobreElemento implements Interaction {

    private final Target target;

    public HoverSobreElemento(Target target) {
        this.target = target;
    }

    public static HoverSobreElemento sobre(Target target) {
        return new HoverSobreElemento(target);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        actor.should(
                seeThat(
                        ElementoEsVisible.EnElPage(
                                target,
                                20,
                                3
                        )
                )
        );

        Actions actions = new Actions(
                BrowseTheWeb.as(actor)
                        .getDriver()
        );

        actions.moveToElement(
                target.resolveFor(actor)
        ).perform();

        FormatoConsola.exito(
                "Se realizó hover sobre: "
                        + target.getName()
        );
    }
}