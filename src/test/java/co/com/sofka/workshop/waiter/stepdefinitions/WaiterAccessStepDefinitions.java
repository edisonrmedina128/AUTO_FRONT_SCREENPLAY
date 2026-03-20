package co.com.sofka.workshop.waiter.stepdefinitions;

import co.com.sofka.workshop.waiter.actors.WorkshopActors;
import co.com.sofka.workshop.waiter.interactions.AcceptBrowserAlert;
import co.com.sofka.workshop.waiter.models.EnvironmentProfile;
import co.com.sofka.workshop.waiter.models.OrderExpectation;
import co.com.sofka.workshop.waiter.models.ProductSelection;
import co.com.sofka.workshop.waiter.models.TableSelection;
import co.com.sofka.workshop.waiter.models.WaiterUser;
import co.com.sofka.workshop.waiter.questions.CurrentUrl;
import co.com.sofka.workshop.waiter.questions.LoginPageDisplayed;
import co.com.sofka.workshop.waiter.questions.OrderSummaryCleared;
import co.com.sofka.workshop.waiter.questions.OrderSummaryItems;
import co.com.sofka.workshop.waiter.questions.SuccessAlertText;
import co.com.sofka.workshop.waiter.questions.TableStatus;
import co.com.sofka.workshop.waiter.tasks.AddProductsToOrder;
import co.com.sofka.workshop.waiter.tasks.LoginWithWorkshopCredentials;
import co.com.sofka.workshop.waiter.tasks.OpenLoginPage;
import co.com.sofka.workshop.waiter.tasks.OpenProtectedWaiterRoute;
import co.com.sofka.workshop.waiter.tasks.SelectAvailableTable;
import co.com.sofka.workshop.waiter.tasks.SubmitCurrentOrder;
import co.com.sofka.workshop.waiter.userinterfaces.WaiterPage;
import co.com.sofka.workshop.waiter.utils.EnvironmentReader;
import co.com.sofka.workshop.waiter.utils.ReportNarratives;
import co.com.sofka.workshop.waiter.utils.WaitStrategies;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.core.Serenity;
import net.serenitybdd.screenplay.Actor;
import org.openqa.selenium.By;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

public class WaiterAccessStepDefinitions {

    private Actor actor;
    private EnvironmentProfile environmentProfile;
    private WaiterUser waiterUser;
    private TableSelection tableSelection;
    private List<ProductSelection> seededProducts;
    private OrderExpectation orderExpectation;
    private String successAlertText;

    @Given("the workshop waiter environment is ready for seeded ordering")
    public void theWorkshopWaiterEnvironmentIsReadyForSeededOrdering() {
        actor = WorkshopActors.teamMember();
        environmentProfile = EnvironmentReader.currentProfile();
        waiterUser = WaiterUser.workshopDefault();
        tableSelection = TableSelection.seeded();
        seededProducts = ProductSelection.seededSelections();
        orderExpectation = OrderExpectation.seeded();
        Serenity.recordReportData()
                .withTitle("Positive scenario narrative")
                .andContents(ReportNarratives.positiveScenario(
                        environmentProfile,
                        tableSelection.tableNumber(),
                        seededProducts.stream().map(ProductSelection::name).toList()
                ));
    }

    @When("the team member signs in through the visible login experience")
    public void theTeamMemberSignsInThroughTheVisibleLoginExperience() {
        actor.attemptsTo(
                OpenLoginPage.now(),
                LoginWithWorkshopCredentials.using(waiterUser)
        );
    }

    @When("the team member selects the seeded available table")
    public void theTeamMemberSelectsTheSeededAvailableTable() {
        assertThat(actor.asksFor(TableStatus.forTable(tableSelection.tableNumber())))
                .as("Seeded table should start available")
                .isEqualTo(tableSelection.expectedInitialStatus());
        actor.attemptsTo(SelectAvailableTable.using(tableSelection));
    }

    @When("the team member adds the seeded products to the active order")
    public void theTeamMemberAddsTheSeededProductsToTheActiveOrder() {
        actor.attemptsTo(AddProductsToOrder.using(seededProducts));
        assertThat(actor.asksFor(OrderSummaryItems.listed()))
                .as("Order summary should list seeded products")
                .containsExactlyInAnyOrderElementsOf(seededProducts.stream().map(ProductSelection::name).toList());
        assertThat(WaiterPage.ORDER_ACTIVE_BADGE.resolveFor(actor).getText())
                .contains(orderExpectation.activeBadgeText());
    }

    @When("the team member submits the active waiter order")
    public void theTeamMemberSubmitsTheActiveWaiterOrder() {
        actor.attemptsTo(SubmitCurrentOrder.now());
        successAlertText = actor.asksFor(SuccessAlertText.value());
        Serenity.recordReportData()
                .withTitle("Positive alert evidence")
                .andContents(ReportNarratives.alertEvidence(successAlertText));
        actor.attemptsTo(AcceptBrowserAlert.now());
        WaitStrategies.waitForText(actor, By.cssSelector("[data-testid='table-status-" + tableSelection.tableNumber() + "']"), tableSelection.expectedFinalStatus());
        WaitStrategies.waitForOptionalInvisibility(actor, By.cssSelector("[data-testid='order-active-badge']"));
    }

    @Then("the waiter order is confirmed through the business success signals")
    public void theWaiterOrderIsConfirmedThroughTheBusinessSuccessSignals() {
        for (String fragment : orderExpectation.alertFragments()) {
            assertThat(successAlertText)
                    .as("Success alert should contain %s", fragment)
                    .contains(fragment);
        }
        assertThat(actor.asksFor(TableStatus.forTable(tableSelection.tableNumber())))
                .as("Selected table should become occupied after submission")
                .isEqualTo(tableSelection.expectedFinalStatus());
        assertThat(actor.asksFor(OrderSummaryCleared.now()))
                .as("Order summary should reset after a successful submission")
                .isTrue();
        assertThat(WaiterPage.ORDER_SUMMARY.resolveFor(actor).getText())
                .contains(orderExpectation.emptySummaryText());
    }

    @Given("an unauthenticated visitor starts a fresh browser session")
    public void anUnauthenticatedVisitorStartsAFreshBrowserSession() {
        actor = WorkshopActors.visitor();
        environmentProfile = EnvironmentReader.currentProfile();
        Serenity.recordReportData()
                .withTitle("Negative scenario narrative")
                .andContents(ReportNarratives.negativeScenario(environmentProfile, "/mesero"));
    }

    @When("the visitor requests the protected waiter route directly")
    public void theVisitorRequestsTheProtectedWaiterRouteDirectly() {
        actor.attemptsTo(OpenProtectedWaiterRoute.directly());
    }

    @Then("the visitor is redirected back to the login experience")
    public void theVisitorIsRedirectedBackToTheLoginExperience() {
        assertThat(actor.asksFor(CurrentUrl.containsPath("/login")))
                .as("Visitor should be redirected to /login")
                .isTrue();
        assertThat(actor.asksFor(LoginPageDisplayed.now()))
                .as("Login page should be visible and waiter-only content should remain hidden")
                .isTrue();
    }
}
