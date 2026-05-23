package com.vikrambhat.milestonemaster.tests.config;

import java.net.URI;

public final class TestConfig {
    private static final String DEFAULT_QA_EMAIL = "qa@milestonemaster.com";
    private static final String DEFAULT_QA_PASSWORD = "Simple123@";
    private static final TestConfig INSTANCE = load();

    private final TestEnvironment environment;
    private final String appBaseUrl;
    private final String apiBaseUrl;
    private final String browser;
    private final boolean headless;
    private final String smokeUserEmail;
    private final String smokeUserPassword;

    private TestConfig(
            TestEnvironment environment,
            String appBaseUrl,
            String apiBaseUrl,
            String browser,
            boolean headless,
            String smokeUserEmail,
            String smokeUserPassword
    ) {
        this.environment = environment;
        this.appBaseUrl = stripTrailingSlash(appBaseUrl);
        this.apiBaseUrl = stripTrailingSlash(apiBaseUrl);
        this.browser = browser;
        this.headless = headless;
        this.smokeUserEmail = smokeUserEmail;
        this.smokeUserPassword = smokeUserPassword;
    }

    public static TestConfig get() {
        return INSTANCE;
    }

    private static TestConfig load() {
        String environmentName = setting("test.env", "TEST_ENV", "qa3");
        TestEnvironment environment = TestEnvironment.from(environmentName);
        String defaultEmail = environment == TestEnvironment.PROD ? "" : DEFAULT_QA_EMAIL;
        String defaultPassword = environment == TestEnvironment.PROD ? "" : DEFAULT_QA_PASSWORD;

        return new TestConfig(
                environment,
                setting("app.base.url", "APP_BASE_URL", environment.defaultAppBaseUrl()),
                setting("api.base.url", "API_BASE_URL", environment.defaultApiBaseUrl()),
                setting("browser", "BROWSER", "chromium"),
                Boolean.parseBoolean(setting("headless", "HEADLESS", "true")),
                setting("smoke.user.email", "SMOKE_USER_EMAIL", defaultEmail),
                setting("smoke.user.password", "SMOKE_USER_PASSWORD", defaultPassword)
        );
    }

    public TestEnvironment environment() {
        return environment;
    }

    public String appBaseUrl() {
        return appBaseUrl;
    }

    public String apiBaseUrl() {
        return apiBaseUrl;
    }

    public String backendBaseUrl() {
        if (apiBaseUrl.endsWith("/api/v1")) {
            return apiBaseUrl.substring(0, apiBaseUrl.length() - "/api/v1".length());
        }
        URI uri = URI.create(apiBaseUrl);
        return uri.getScheme() + "://" + uri.getAuthority();
    }

    public String browser() {
        return browser;
    }

    public boolean headless() {
        return headless;
    }

    public String smokeUserEmail() {
        requireSmokeCredentials();
        return smokeUserEmail;
    }

    public String smokeUserPassword() {
        requireSmokeCredentials();
        return smokeUserPassword;
    }

    private void requireSmokeCredentials() {
        if (isBlank(smokeUserEmail) || isBlank(smokeUserPassword)) {
            throw new IllegalStateException(
                    "Smoke credentials are required. Set SMOKE_USER_EMAIL and SMOKE_USER_PASSWORD."
            );
        }
    }

    private static String setting(String propertyName, String environmentName, String fallback) {
        String propertyValue = System.getProperty(propertyName);
        if (!isBlank(propertyValue)) {
            return propertyValue.trim();
        }

        String environmentValue = System.getenv(environmentName);
        if (!isBlank(environmentValue)) {
            return environmentValue.trim();
        }

        return fallback;
    }

    private static String stripTrailingSlash(String value) {
        return value.endsWith("/") ? value.substring(0, value.length() - 1) : value;
    }

    private static boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
