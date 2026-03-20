package co.com.sofka.workshop.waiter.models;

public record EnvironmentProfile(
        String baseUrl,
        String browser,
        int waitTimeoutSeconds,
        String seededDataProfile,
        String credentialsAlias
) {
}
