package co.com.sofka.workshop.waiter.utils;

import co.com.sofka.workshop.waiter.models.EnvironmentProfile;

import java.util.List;
import java.util.StringJoiner;

public final class ReportNarratives {

    private ReportNarratives() {
    }

    public static String positiveScenario(EnvironmentProfile profile, String tableNumber, List<String> products) {
        return new StringJoiner(" ")
                .add("Waiter order submission using the visible login flow against")
                .add(profile.baseUrl())
                .add("for table")
                .add(tableNumber)
                .add("with products")
                .add(String.join(", ", products) + ".")
                .toString();
    }

    public static String negativeScenario(EnvironmentProfile profile, String requestedRoute) {
        return "Unauthenticated visitor tries to open " + requestedRoute + " on " + profile.baseUrl()
                + " and is redirected to the login experience.";
    }

    public static String alertEvidence(String alertText) {
        return "Captured success alert: " + alertText.replace(System.lineSeparator(), " | ");
    }
}
