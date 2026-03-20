package co.com.sofka.workshop.waiter.models;

import com.fasterxml.jackson.databind.JsonNode;
import co.com.sofka.workshop.waiter.utils.TestDataLoader;

import java.util.ArrayList;
import java.util.List;

public record OrderExpectation(
        List<String> alertFragments,
        String emptySummaryText,
        String activeBadgeText
) {

    public static OrderExpectation seeded() {
        JsonNode expectationNode = TestDataLoader.waiterFixtures().path("orderExpectation");
        List<String> fragments = new ArrayList<>();
        for (JsonNode fragment : expectationNode.path("alertFragments")) {
            fragments.add(fragment.asText());
        }
        return new OrderExpectation(
                fragments,
                expectationNode.path("emptySummaryText").asText(),
                expectationNode.path("activeBadgeText").asText()
        );
    }
}
