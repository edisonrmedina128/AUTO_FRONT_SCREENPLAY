package co.com.sofka.workshop.waiter.interactions;

import co.com.sofka.workshop.waiter.utils.WaitStrategies;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.targets.Target;

public final class WaitUntilVisible {

    private WaitUntilVisible() {
    }

    public static Performable on(Target target) {
        return Task.where("Wait until " + target.getName() + " is visible", WaitStrategies.untilVisible(target));
    }
}
