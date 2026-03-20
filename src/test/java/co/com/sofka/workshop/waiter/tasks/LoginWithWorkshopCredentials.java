package co.com.sofka.workshop.waiter.tasks;

import co.com.sofka.workshop.waiter.interactions.ClickOn;
import co.com.sofka.workshop.waiter.interactions.EnterText;
import co.com.sofka.workshop.waiter.models.WaiterUser;
import co.com.sofka.workshop.waiter.userinterfaces.LoginPage;
import co.com.sofka.workshop.waiter.userinterfaces.WaiterPage;
import co.com.sofka.workshop.waiter.utils.WaitStrategies;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.thucydides.core.annotations.Step;

public class LoginWithWorkshopCredentials implements Task {

    private final WaiterUser user;

    public LoginWithWorkshopCredentials(WaiterUser user) {
        this.user = user;
    }

    public static LoginWithWorkshopCredentials using(WaiterUser user) {
        return Tasks.instrumented(LoginWithWorkshopCredentials.class, user);
    }

    @Override
    @Step("{0} signs in through the visible login form as #user.emailOrUsername")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                EnterText.into(LoginPage.EMAIL, user.emailOrUsername()),
                EnterText.into(LoginPage.PASSWORD, user.password()),
                ClickOn.the(LoginPage.SUBMIT)
        );
        WaitStrategies.waitForUrlContains(actor, "/mesero");
        actor.attemptsTo(co.com.sofka.workshop.waiter.interactions.WaitUntilVisible.on(WaiterPage.TABLE_CARD_A1));
    }
}
