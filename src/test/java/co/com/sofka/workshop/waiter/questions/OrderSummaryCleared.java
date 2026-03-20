package co.com.sofka.workshop.waiter.questions;

import co.com.sofka.workshop.waiter.userinterfaces.WaiterPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class OrderSummaryCleared implements Question<Boolean> {

    public static OrderSummaryCleared now() {
        return new OrderSummaryCleared();
    }

    @Override
    public Boolean answeredBy(Actor actor) {
        boolean emptyMessageVisible = WaiterPage.EMPTY_ORDER_MESSAGE.resolveFor(actor).isVisible();
        boolean activeBadgeVisible = !WaiterPage.ORDER_ACTIVE_BADGE.resolveAllFor(actor).isEmpty()
                && WaiterPage.ORDER_ACTIVE_BADGE.resolveFor(actor).isVisible();
        return emptyMessageVisible && !activeBadgeVisible;
    }
}
