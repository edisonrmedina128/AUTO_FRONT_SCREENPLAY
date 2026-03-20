package co.com.sofka.workshop.waiter.utils;

import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.actions.WaitUntil;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isNotVisible;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public final class WaitStrategies {

    private WaitStrategies() {
    }

    public static Duration defaultTimeout() {
        return Duration.ofSeconds(EnvironmentReader.currentProfile().waitTimeoutSeconds());
    }

    public static Performable untilVisible(Target target) {
        return WaitUntil.the(target, isVisible()).forNoMoreThan(defaultTimeout().toSeconds()).seconds();
    }

    public static Performable untilClickable(Target target) {
        return WaitUntil.the(target, isClickable()).forNoMoreThan(defaultTimeout().toSeconds()).seconds();
    }

    public static Performable untilNotVisible(Target target) {
        return WaitUntil.the(target, isNotVisible()).forNoMoreThan(defaultTimeout().toSeconds()).seconds();
    }

    public static void waitForUrlContains(Actor actor, String expectedPath) {
        waitWith(actor).until(ExpectedConditions.urlContains(expectedPath));
    }

    public static void waitForAlert(Actor actor) {
        waitWith(actor).until(ExpectedConditions.alertIsPresent());
    }

    public static String waitForAlertAndGetText(Actor actor) {
        Alert alert = waitWith(actor).until(ExpectedConditions.alertIsPresent());
        return alert.getText();
    }

    public static void waitForText(Actor actor, By locator, String expectedText) {
        waitWith(actor).until(ExpectedConditions.textToBe(locator, expectedText));
    }

    public static boolean waitForOptionalInvisibility(Actor actor, By locator) {
        try {
            return waitWith(actor).until(ExpectedConditions.invisibilityOfElementLocated(locator));
        } catch (TimeoutException exception) {
            return false;
        }
    }

    public static WebDriverWait waitWith(Actor actor) {
        WebDriver driver = BrowseTheWeb.as(actor).getDriver();
        return new WebDriverWait(driver, defaultTimeout());
    }
}
