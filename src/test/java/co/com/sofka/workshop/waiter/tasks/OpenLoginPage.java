package co.com.sofka.workshop.waiter.tasks;

import co.com.sofka.workshop.waiter.interactions.WaitUntilVisible;
import co.com.sofka.workshop.waiter.userinterfaces.LoginPage;
import co.com.sofka.workshop.waiter.utils.EnvironmentReader;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Open;

public final class OpenLoginPage {

    private OpenLoginPage() {
    }

    public static Task now() {
        String baseUrl = EnvironmentReader.currentProfile().baseUrl();
        String loginUrl = baseUrl.endsWith("/") ? baseUrl + "login" : baseUrl + "/login";
        return Task.where(
                "Open the visible FoodTech login page",
                Open.url(loginUrl),
                WaitUntilVisible.on(LoginPage.TITLE)
        );
    }
}
