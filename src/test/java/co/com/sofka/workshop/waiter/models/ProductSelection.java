package co.com.sofka.workshop.waiter.models;

import com.fasterxml.jackson.databind.JsonNode;
import co.com.sofka.workshop.waiter.utils.TestDataLoader;

import java.util.ArrayList;
import java.util.List;

public record ProductSelection(
        String name,
        String type,
        String selectorKey,
        int quantity
) {

    public static List<ProductSelection> seededSelections() {
        List<ProductSelection> products = new ArrayList<>();
        for (JsonNode productNode : TestDataLoader.waiterFixtures().path("products")) {
            products.add(new ProductSelection(
                    productNode.path("name").asText(),
                    productNode.path("type").asText(),
                    productNode.path("selectorKey").asText(),
                    productNode.path("quantity").asInt(1)
            ));
        }
        return products;
    }
}
