package interaction;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.JavascriptExecutor;

public class ScrollElementoCentro implements Interaction {

    private final Target target;

    public ScrollElementoCentro(Target target) {
        this.target = target;
    }

    public static ScrollElementoCentro hacia(Target target) {
        return new ScrollElementoCentro(target);
    }

    @Override
    public <T extends Actor> void performAs(T actor) {

        JavascriptExecutor js =
                (JavascriptExecutor)
                        BrowseTheWeb.as(actor)
                                .getDriver();

        js.executeScript(
                "arguments[0].scrollIntoView({block:'center'});",
                target.resolveFor(actor)
        );
    }
}