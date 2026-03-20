package co.com.sofka.workshop.waiter.questions;

import co.com.sofka.workshop.waiter.userinterfaces.WaiterPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.targets.Target;

import java.util.List;
import java.util.stream.Collectors;

public class OrderSummaryItems implements Question<List<String>> {

    public static OrderSummaryItems listed() {
        return new OrderSummaryItems();
    }

    @Override
    public List<String> answeredBy(Actor actor) {
        Target orderItemNames = Target.the("order item names")
                .locatedBy("[data-testid='order-item-name']");
        return orderItemNames.resolveAllFor(actor)
                .stream()
                .map(element -> element.getText().trim())
                .collect(Collectors.toList());
    }
}
