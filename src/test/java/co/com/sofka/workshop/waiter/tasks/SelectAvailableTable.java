package co.com.sofka.workshop.waiter.tasks;

import co.com.sofka.workshop.waiter.interactions.ClickOn;
import co.com.sofka.workshop.waiter.interactions.WaitUntilVisible;
import co.com.sofka.workshop.waiter.models.TableSelection;
import co.com.sofka.workshop.waiter.userinterfaces.WaiterPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.thucydides.core.annotations.Step;

public class SelectAvailableTable implements Task {

    private final TableSelection tableSelection;

    public SelectAvailableTable(TableSelection tableSelection) {
        this.tableSelection = tableSelection;
    }

    public static SelectAvailableTable using(TableSelection tableSelection) {
        return Tasks.instrumented(SelectAvailableTable.class, tableSelection);
    }

    @Override
    @Step("{0} selects the seeded table #tableSelection.tableNumber")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                WaitUntilVisible.on(WaiterPage.tableCard(tableSelection.tableNumber())),
                ClickOn.the(WaiterPage.tableCard(tableSelection.tableNumber())),
                WaitUntilVisible.on(WaiterPage.ORDER_SUMMARY)
        );
    }
}
