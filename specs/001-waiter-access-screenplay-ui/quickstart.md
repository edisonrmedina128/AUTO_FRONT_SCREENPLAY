# Quickstart: Waiter Access and Protected Navigation Validation

## Prerequisites

- Java 17 installed and available on `PATH`
- Gradle wrapper available in this repository
- Chrome available for Serenity WebDriver
- Frontend repository `../FoodTech-Front2` available locally
- Reachable workshop backend with seeded/resettable data
- Valid workshop credentials exported at runtime

## 1. Start the system under test

From `../FoodTech-Front2`:

```bash
npm install
cp .env.example .env
npm run dev
```

Ensure the frontend is reachable at the base URL configured for the automation
run, for example `http://localhost:5173`.

## 2. Provide automation runtime configuration

Example environment variables:

```bash
export APP_BASE_URL=http://localhost:5173
export WORKSHOP_USER_EMAIL=waiter@example.com
export WORKSHOP_USER_PASSWORD='change-me'
export SERENITY_BROWSER=chrome
export SERENITY_TIMEOUT_SECONDS=10
```

The automation project should map these values into Serenity configuration so no
URLs or credentials are hard-coded in tasks or step definitions.

## 3. Execute the full workshop suite

```bash
./gradlew clean test aggregate \
  -Denvironment=workshop \
  -Dwebdriver.base.url=$APP_BASE_URL \
  -Dworkshop.user.email=$WORKSHOP_USER_EMAIL \
  -Dworkshop.user.password=$WORKSHOP_USER_PASSWORD
```

## 4. Execute a single scenario during development

```bash
./gradlew test aggregate \
  -Dcucumber.filter.tags='@positive' \
  -Denvironment=workshop \
  -Dwebdriver.base.url=$APP_BASE_URL
```

Replace `@positive` with `@negative` to validate the protected-route redirect
scenario independently.

## 5. Expected results

- The positive scenario logs in through the visible login form, reaches the
  waiter module, selects the seeded table, adds the seeded products, submits the
  order, accepts the success alert, and confirms the occupied table plus cleared
  order summary.
- The negative scenario opens `/mesero` with a fresh unauthenticated browser and
  confirms redirect to `/login` without showing waiter content.
- Serenity generates readable reports under `target/site/serenity/`.

## 6. Troubleshooting guidelines

- If login fails, verify workshop credentials and backend reachability before
  changing test code.
- If the positive flow becomes flaky, verify the seeded table and product data
  were reset correctly.
- If redirect validation fails, verify the browser session starts clean and that
  no previous auth token remains.
- If waits time out, prefer updating explicit wait conditions around visible
  business outcomes instead of adding sleeps.
