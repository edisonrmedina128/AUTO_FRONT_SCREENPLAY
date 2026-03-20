package co.com.sofka.workshop.waiter.interactions;

import co.com.sofka.workshop.waiter.utils.WaitStrategies;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.targets.Target;

public final class ClickOn {

    private ClickOn() {
    }

    public static Performable the(Target target) {
        return Task.where(
                "Click on " + target.getName(),
                WaitStrategies.untilClickable(target),
                Click.on(target)
        );
    }
}
