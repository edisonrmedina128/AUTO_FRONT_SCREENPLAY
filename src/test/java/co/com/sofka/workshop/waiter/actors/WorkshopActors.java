package co.com.sofka.workshop.waiter.actors;

import co.com.sofka.workshop.waiter.abilities.UseTheWeb;
import net.serenitybdd.screenplay.Actor;

public final class WorkshopActors {

    private WorkshopActors() {
    }

    public static Actor teamMember() {
        return build("Team Member");
    }

    public static Actor visitor() {
        return build("Visitor");
    }

    private static Actor build(String name) {
        Actor actor = Actor.named(name);
        actor.can(UseTheWeb.withActiveBrowser());
        return actor;
    }
}
