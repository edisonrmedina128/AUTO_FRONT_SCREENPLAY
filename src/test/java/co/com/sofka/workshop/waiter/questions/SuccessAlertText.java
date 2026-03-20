package co.com.sofka.workshop.waiter.questions;

import co.com.sofka.workshop.waiter.utils.WaitStrategies;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class SuccessAlertText implements Question<String> {

    public static SuccessAlertText value() {
        return new SuccessAlertText();
    }

    @Override
    public String answeredBy(Actor actor) {
        return WaitStrategies.waitForAlertAndGetText(actor);
    }
}
