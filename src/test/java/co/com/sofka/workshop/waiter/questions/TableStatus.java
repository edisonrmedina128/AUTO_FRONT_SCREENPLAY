package co.com.sofka.workshop.waiter.questions;

import co.com.sofka.workshop.waiter.userinterfaces.WaiterPage;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

public class TableStatus implements Question<String> {

    private final String tableNumber;

    public TableStatus(String tableNumber) {
        this.tableNumber = tableNumber;
    }

    public static TableStatus forTable(String tableNumber) {
        return new TableStatus(tableNumber);
    }

    @Override
    public String answeredBy(Actor actor) {
        return WaiterPage.tableStatus(tableNumber).resolveFor(actor).getText().trim();
    }
}
