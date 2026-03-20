package co.com.sofka.workshop.waiter.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public final class WaiterPage {

    public static final Target STATION_HEADING = Target.the("waiter station heading")
            .located(By.xpath("//h1[normalize-space()='Waiter Station']"));
    public static final Target TABLE_CARD_A1 = tableCard("A1");
    public static final Target TABLE_STATUS_A1 = tableStatus("A1");
    public static final Target PRODUCT_CARD_GIN_TONIC_PREMIUM = productCard("gin-tonic-premium");
    public static final Target PRODUCT_CARD_RISOTTO_DE_TRUFA_NEGRA = productCard("risotto-de-trufa-negra");
    public static final Target ORDER_SUMMARY = Target.the("order summary panel")
            .located(By.cssSelector("[data-testid='order-summary']"));
    public static final Target ORDER_ACTIVE_BADGE = Target.the("order active badge")
            .located(By.cssSelector("[data-testid='order-active-badge']"));
    public static final Target ORDER_PRODUCTS_LIST = Target.the("order products list")
            .located(By.cssSelector("[data-testid='order-products-list']"));
    public static final Target TOTAL_ITEMS_COUNT = Target.the("order total items count")
            .located(By.cssSelector("[data-testid='total-items-count']"));
    public static final Target SUBMIT_ORDER_BUTTON = Target.the("submit order button")
            .located(By.cssSelector("[data-testid='submit-order-btn']"));
    public static final Target EMPTY_ORDER_MESSAGE = Target.the("empty order message")
            .located(By.xpath("//*[@data-testid='order-summary']//*[contains(normalize-space(),'Selecciona productos para crear un pedido')]"));

    private WaiterPage() {
    }

    public static Target tableCard(String tableNumber) {
        return Target.the("table card " + tableNumber)
                .located(By.cssSelector("[data-testid='table-card-" + tableNumber + "']"));
    }

    public static Target tableStatus(String tableNumber) {
        return Target.the("table status " + tableNumber)
                .located(By.cssSelector("[data-testid='table-status-" + tableNumber + "']"));
    }

    public static Target productCard(String productSlug) {
        return Target.the("product card " + productSlug)
                .located(By.cssSelector("[data-testid='product-card-" + productSlug + "']"));
    }

    public static Target orderItem(String productSlug) {
        return Target.the("order item " + productSlug)
                .located(By.cssSelector("[data-testid='order-item-" + productSlug + "']"));
    }
}
