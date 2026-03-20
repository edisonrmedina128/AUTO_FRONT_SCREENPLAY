package co.com.sofka.workshop.waiter.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public final class NavigationBar {

    public static final Target APP_TITLE = Target.the("FoodTech navigation title")
            .located(By.xpath("//nav//*[normalize-space()='FoodTech']"));
    public static final Target WAITER_MODULE_LINK = Target.the("Mesero navigation link")
            .located(By.cssSelector("a[href='/mesero']"));
    public static final Target LOGOUT_BUTTON = Target.the("logout button")
            .located(By.cssSelector("nav button"));

    private NavigationBar() {
    }
}
