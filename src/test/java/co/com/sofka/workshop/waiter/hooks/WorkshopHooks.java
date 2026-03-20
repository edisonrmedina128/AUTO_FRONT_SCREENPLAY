package co.com.sofka.workshop.waiter.hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import net.serenitybdd.core.Serenity;
import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoAlertPresentException;
import org.openqa.selenium.WebDriver;

public class WorkshopHooks {

    @Before
    public void prepareFreshBrowserSession() {
        WebDriver driver = Serenity.getDriver();
        driver.manage().deleteAllCookies();
        clearBrowserStorage(driver);
        driver.manage().window().maximize();
    }

    @After
    public void clearScenarioArtifacts() {
        WebDriver driver = Serenity.getDriver();
        acceptPendingAlert(driver);
        driver.manage().deleteAllCookies();
        clearBrowserStorage(driver);
    }

    private void clearBrowserStorage(WebDriver driver) {
        if (driver instanceof JavascriptExecutor javascriptExecutor) {
            javascriptExecutor.executeScript("window.localStorage.clear();");
            javascriptExecutor.executeScript("window.sessionStorage.clear();");
        }
    }

    private void acceptPendingAlert(WebDriver driver) {
        try {
            Alert alert = driver.switchTo().alert();
            alert.accept();
        } catch (NoAlertPresentException ignored) {
            // Nothing to clean.
        }
    }
}
