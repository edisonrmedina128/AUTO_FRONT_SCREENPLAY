package co.com.sofka.workshop.waiter.abilities;

import net.serenitybdd.core.Serenity;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;

public final class UseTheWeb {

    private UseTheWeb() {
    }

    public static BrowseTheWeb withActiveBrowser() {
        return BrowseTheWeb.with(Serenity.getDriver());
    }
}
