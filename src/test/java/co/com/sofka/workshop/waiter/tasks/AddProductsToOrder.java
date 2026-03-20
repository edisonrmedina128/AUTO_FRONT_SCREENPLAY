package co.com.sofka.workshop.waiter.tasks;

import co.com.sofka.workshop.waiter.interactions.ClickOn;
import co.com.sofka.workshop.waiter.interactions.WaitUntilVisible;
import co.com.sofka.workshop.waiter.models.ProductSelection;
import co.com.sofka.workshop.waiter.userinterfaces.WaiterPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.thucydides.core.annotations.Step;

import java.util.List;

public class AddProductsToOrder implements Task {

    private final List<ProductSelection> products;

    public AddProductsToOrder(List<ProductSelection> products) {
        this.products = products;
    }

    public static AddProductsToOrder using(List<ProductSelection> products) {
        return Tasks.instrumented(AddProductsToOrder.class, products);
    }

    @Override
    @Step("{0} adds the seeded products to the current waiter order")
    public <T extends Actor> void performAs(T actor) {
        for (ProductSelection product : products) {
            for (int count = 0; count < product.quantity(); count++) {
                actor.attemptsTo(
                        WaitUntilVisible.on(WaiterPage.productCard(product.selectorKey().replace("product-card-", ""))),
                        ClickOn.the(WaiterPage.productCard(product.selectorKey().replace("product-card-", "")))
                );
            }
        }
        actor.attemptsTo(WaitUntilVisible.on(WaiterPage.ORDER_ACTIVE_BADGE));
    }
}
