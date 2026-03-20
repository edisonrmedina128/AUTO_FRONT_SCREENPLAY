# AUTO_FRONT_SCREENPLAY

Serenity BDD + Cucumber + Selenium WebDriver + Screenplay automation skeleton for the approved **waiter access and protected navigation** feature.

## Scope covered

This suite intentionally covers **exactly two independent scenarios** against `../FoodTech-Front2`:

1. **Positive waiter flow**: real login through the visible UI, navigate to `/mesero`, select seeded table `A1`, add `Gin Tonic Premium` and `Risotto de Trufa Negra`, submit the order, accept the success alert, and verify the occupied-table + cleared-summary state.
2. **Negative protected-route flow**: direct unauthenticated access to `/mesero` must redirect to `/login` without exposing waiter-only content.

This coverage is kept separate from the existing login-only POM/Page Factory tests.

## Project structure

```text
build.gradle
settings.gradle
gradle.properties
serenity.conf
src/test/java/co/com/sofka/workshop/waiter/
├── abilities/
├── actors/
├── hooks/
├── interactions/
├── models/
├── questions/
├── runners/
├── stepdefinitions/
├── tasks/
├── userinterfaces/
└── utils/
src/test/resources/
├── features/
└── test-data/
```

## Prerequisites

- **Java 17 JDK** available on `PATH` (`java` and `javac`)
- **Gradle** available on `PATH`, or add a Gradle wrapper before CI standardization
- **Google Chrome** installed for Serenity-managed WebDriver
- Reachable frontend app in `../FoodTech-Front2`
- Reachable backend with **seeded/resettable workshop data**
- Runtime credentials exported through environment variables or `-D` system properties

## Required runtime configuration

Use environment variables or JVM properties. The code resolves values in this order:

1. JVM system properties
2. Environment variables
3. `src/test/resources/test-data/workshop-user.properties` defaults/placeholders

### Recommended environment variables

```bash
export APP_BASE_URL=http://localhost:5173
export WORKSHOP_USER_EMAIL=waiter@example.com
export WORKSHOP_USER_PASSWORD='change-me'
export SERENITY_BROWSER=chrome
export SERENITY_TIMEOUT_SECONDS=10
```

### Equivalent JVM properties

```bash
gradle test aggregate \
  -Dwebdriver.base.url=http://localhost:5173 \
  -Dworkshop.user.email=waiter@example.com \
  -Dworkshop.user.password='change-me' \
  -Dserenity.browser=chrome \
  -Dserenity.timeout.seconds=10
```

## Start the system under test

From `../FoodTech-Front2`:

```bash
npm install
cp .env.example .env
npm run dev
```

Confirm the application is reachable at the configured `APP_BASE_URL` before executing the automation.

## Execute the suite

### Full suite

```bash
gradle clean test aggregate
```

### Positive scenario only

```bash
gradle clean test aggregate -Dcucumber.filter.tags='@positive'
```

### Negative scenario only

```bash
gradle clean test aggregate -Dcucumber.filter.tags='@negative'
```

## Serenity evidence

Successful executions should generate Serenity reporting artifacts under:

```text
target/site/serenity/
```

The suite is designed to provide readable evidence for:

- the business login entry path
- the direct redirect back to `/login`
- the success alert text
- the final table state (`Ocupada`)
- the cleared order summary

## Notes and constraints

- Stable selectors from the SUT are preferred (`id="email"`, `id="password"`, waiter `data-testid` values)
- Browser synchronization uses explicit waits and **no arbitrary sleeps**
- Session cleanup happens per scenario through Cucumber hooks plus Serenity browser restart settings
- `workshop-user.properties` contains placeholders only; real workshop credentials should be provided at runtime
