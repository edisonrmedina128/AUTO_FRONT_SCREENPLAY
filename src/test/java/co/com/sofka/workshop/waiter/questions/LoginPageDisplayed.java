package co.com.sofka.workshop.waiter.questions;

import co.com.sofka.workshop.waiter.userinterfaces.LoginPage;
import co.com.sofka.workshop.waiter.userinterfaces.WaiterPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;

import java.util.List;

public class LoginPageDisplayed implements Question<Boolean> {

    private final List<Target> protectedTargets;

    public LoginPageDisplayed(List<Target> protectedTargets) {
        this.protectedTargets = protectedTargets;
    }

    public static LoginPageDisplayed now() {
        return new LoginPageDisplayed(List.of(WaiterPage.STATION_HEADING, WaiterPage.TABLE_CARD_A1));
    }

    public static LoginPageDisplayed hiding(Target... protectedTargets) {
        return new LoginPageDisplayed(List.of(protectedTargets));
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        String currentUrl = CurrentUrl.value().answeredBy(actor);
        boolean loginTitleVisible = !LoginPage.TITLE.resolveAllFor(actor).isEmpty() && LoginPage.TITLE.resolveFor(actor).isVisible();
        boolean protectedContentHidden = protectedTargets.stream().allMatch(target ->
                target.resolveAllFor(actor).isEmpty() || target.resolveAllFor(actor).stream().noneMatch(element -> element.isVisible())
        );
        return currentUrl.contains("/login") && loginTitleVisible && protectedContentHidden;
    }
}
