package co.com.sofka.workshop.waiter.utils;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.util.Objects;

public final class TestDataLoader {

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    private TestDataLoader() {
    }

    public static JsonNode waiterFixtures() {
        try (InputStream inputStream = TestDataLoader.class.getClassLoader()
                .getResourceAsStream("test-data/waiter-order-fixtures.json")) {
            if (Objects.isNull(inputStream)) {
                throw new IllegalStateException("Fixture file test-data/waiter-order-fixtures.json is missing");
            }
            return OBJECT_MAPPER.readTree(inputStream);
        } catch (IOException exception) {
            throw new UncheckedIOException("Unable to load waiter-order-fixtures.json", exception);
        }
    }
}
