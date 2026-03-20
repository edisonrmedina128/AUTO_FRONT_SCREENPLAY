package co.com.sofka.workshop.waiter.interactions;

import co.com.sofka.workshop.waiter.utils.WaitStrategies;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Clear;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.targets.Target;

public final class EnterText {

    private EnterText() {
    }

    public static Performable into(Target target, String value) {
        return Task.where(
                "Enter text into " + target.getName(),
                WaitStrategies.untilVisible(target),
                Clear.field(target),
                Enter.theValue(value).into(target)
        );
    }
}
