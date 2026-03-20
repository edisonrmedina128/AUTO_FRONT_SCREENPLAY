package co.com.sofka.workshop.waiter.questions;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;

public class CurrentUrl implements Question<String> {

    public static CurrentUrl value() {
        return new CurrentUrl();
    }

    public static Question<Boolean> containsPath(String expectedPath) {
        return actor -> value().answeredBy(actor).contains(expectedPath);
    }

    @Override
    public String answeredBy(Actor actor) {
        return BrowseTheWeb.as(actor).getDriver().getCurrentUrl();
    }
}
