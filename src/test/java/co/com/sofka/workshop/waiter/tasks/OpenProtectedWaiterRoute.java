package co.com.sofka.workshop.waiter.tasks;

import co.com.sofka.workshop.waiter.utils.EnvironmentReader;
import co.com.sofka.workshop.waiter.utils.WaitStrategies;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Open;
import net.thucydides.core.annotations.Step;

public class OpenProtectedWaiterRoute implements Task {

    public static OpenProtectedWaiterRoute directly() {
        return Tasks.instrumented(OpenProtectedWaiterRoute.class);
    }

    @Override
    @Step("{0} requests the protected waiter route directly")
    public <T extends Actor> void performAs(T actor) {
        String baseUrl = EnvironmentReader.currentProfile().baseUrl();
        String protectedUrl = baseUrl.endsWith("/") ? baseUrl + "mesero" : baseUrl + "/mesero";
        actor.attemptsTo(Open.url(protectedUrl));
        WaitStrategies.waitForUrlContains(actor, "/login");
    }
}
