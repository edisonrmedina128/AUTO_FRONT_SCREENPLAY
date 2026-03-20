package co.com.sofka.workshop.waiter.tasks;

import co.com.sofka.workshop.waiter.interactions.ClickOn;
import co.com.sofka.workshop.waiter.userinterfaces.WaiterPage;
import co.com.sofka.workshop.waiter.utils.WaitStrategies;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.thucydides.core.annotations.Step;

public class SubmitCurrentOrder implements Task {

    public static SubmitCurrentOrder now() {
        return Tasks.instrumented(SubmitCurrentOrder.class);
    }

    @Override
    @Step("{0} submits the active waiter order")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(ClickOn.the(WaiterPage.SUBMIT_ORDER_BUTTON));
        WaitStrategies.waitForAlert(actor);
    }
}
