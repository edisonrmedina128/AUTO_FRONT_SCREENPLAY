package co.com.sofka.workshop.waiter.interactions;

import co.com.sofka.workshop.waiter.utils.WaitStrategies;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.thucydides.core.annotations.Step;
import org.openqa.selenium.Alert;

public class AcceptBrowserAlert implements Interaction {

    public static AcceptBrowserAlert now() {
        return Tasks.instrumented(AcceptBrowserAlert.class);
    }

    @Override
    @Step("{0} accepts the browser confirmation alert")
    public <T extends Actor> void performAs(T actor) {
        WaitStrategies.waitForAlert(actor);
        Alert alert = WaitStrategies.waitWith(actor).until(driver -> driver.switchTo().alert());
        alert.accept();
    }
}
