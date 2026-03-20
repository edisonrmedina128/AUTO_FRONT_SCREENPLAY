package co.com.sofka.workshop.waiter.models;

import co.com.sofka.workshop.waiter.utils.EnvironmentReader;

public record WaiterUser(
        String displayName,
        String emailOrUsername,
        String password,
        String entryMode
) {

    public static WaiterUser workshopDefault() {
        return new WaiterUser(
                EnvironmentReader.workshopUserDisplayName(),
                EnvironmentReader.workshopUserEmail(),
                EnvironmentReader.workshopUserPassword(),
                "REAL_LOGIN"
        );
    }
}
