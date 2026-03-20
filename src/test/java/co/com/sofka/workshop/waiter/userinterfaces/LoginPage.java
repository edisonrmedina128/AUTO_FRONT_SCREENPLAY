package co.com.sofka.workshop.waiter.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public final class LoginPage {

    public static final Target EMAIL = Target.the("login email field")
            .located(By.id("email"));
    public static final Target PASSWORD = Target.the("login password field")
            .located(By.id("password"));
    public static final Target SUBMIT = Target.the("login submit button")
            .located(By.cssSelector("button[type='submit']"));
    public static final Target TITLE = Target.the("FoodTech login title")
            .located(By.xpath("//h1[normalize-space()='FoodTech Login']"));
    public static final Target DEMO_MODE = Target.the("demo mode checkbox")
            .located(By.id("demoMode"));

    private LoginPage() {
    }
}
