package co.com.sofka.workshop.waiter.utils;

import co.com.sofka.workshop.waiter.models.EnvironmentProfile;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.util.Objects;
import java.util.Properties;

public final class EnvironmentReader {

    private static final Properties WORKSHOP_PROPERTIES = loadProperties("test-data/workshop-user.properties");

    private EnvironmentReader() {
    }

    public static EnvironmentProfile currentProfile() {
        return new EnvironmentProfile(
                readValue("webdriver.base.url", "APP_BASE_URL", "http://localhost:5173"),
                readValue("serenity.browser", "SERENITY_BROWSER", "chrome"),
                Integer.parseInt(readValue("serenity.timeout.seconds", "SERENITY_TIMEOUT_SECONDS", "10")),
                readValue("workshop.seeded.profile", "WORKSHOP_SEEDED_PROFILE", propertyOrDefault("workshop.seeded.profile", "workshop-seeded")),
                readValue("workshop.credentials.alias", "WORKSHOP_CREDENTIALS_ALIAS", propertyOrDefault("workshop.credentials.alias", "default"))
        );
    }

    public static String workshopUserEmail() {
        return readValue("workshop.user.email", "WORKSHOP_USER_EMAIL", propertyOrDefault("workshop.user.email", "waiter@example.com"));
    }

    public static String workshopUserPassword() {
        return readValue("workshop.user.password", "WORKSHOP_USER_PASSWORD", propertyOrDefault("workshop.user.password", "change-me"));
    }

    public static String workshopUserDisplayName() {
        return propertyOrDefault("workshop.user.displayName", "Team Member");
    }

    public static String seededTableNumber() {
        return propertyOrDefault("workshop.table.number", "A1");
    }

    public static String readValue(String systemPropertyKey, String environmentKey, String defaultValue) {
        String fromSystemProperty = trimToNull(System.getProperty(systemPropertyKey));
        if (fromSystemProperty != null) {
            return fromSystemProperty;
        }

        String fromEnvironment = trimToNull(System.getenv(environmentKey));
        if (fromEnvironment != null) {
            return fromEnvironment;
        }

        return defaultValue;
    }

    private static String propertyOrDefault(String key, String fallback) {
        return trimToNull(WORKSHOP_PROPERTIES.getProperty(key)) != null ? WORKSHOP_PROPERTIES.getProperty(key).trim() : fallback;
    }

    private static Properties loadProperties(String resourcePath) {
        try (InputStream inputStream = EnvironmentReader.class.getClassLoader().getResourceAsStream(resourcePath)) {
            if (Objects.isNull(inputStream)) {
                return new Properties();
            }
            Properties properties = new Properties();
            properties.load(inputStream);
            return properties;
        } catch (IOException exception) {
            throw new UncheckedIOException("Unable to load resource: " + resourcePath, exception);
        }
    }

    private static String trimToNull(String value) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }
}
