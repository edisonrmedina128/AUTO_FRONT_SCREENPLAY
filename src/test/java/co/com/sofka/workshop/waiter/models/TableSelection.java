package co.com.sofka.workshop.waiter.models;

import com.fasterxml.jackson.databind.JsonNode;
import co.com.sofka.workshop.waiter.utils.TestDataLoader;

public record TableSelection(
        String tableNumber,
        String selectorKey,
        String expectedInitialStatus,
        String expectedFinalStatus
) {

    public static TableSelection seeded() {
        JsonNode tableNode = TestDataLoader.waiterFixtures().path("table");
        return new TableSelection(
                tableNode.path("number").asText(),
                tableNode.path("selectorKey").asText(),
                tableNode.path("expectedInitialStatus").asText(),
                tableNode.path("expectedFinalStatus").asText()
        );
    }
}
