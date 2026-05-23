package com.vikrambhat.milestonemaster.tests.config;

import java.util.Arrays;

public enum TestEnvironment {
    QA3("qa3", "http://localhost:3001", "http://localhost:8081/api/v1"),
    QA("qa", "http://localhost:3002", "http://localhost:8082/api/v1"),
    PROD("prod", "http://localhost:3003", "http://localhost:8083/api/v1");

    private final String key;
    private final String defaultAppBaseUrl;
    private final String defaultApiBaseUrl;

    TestEnvironment(String key, String defaultAppBaseUrl, String defaultApiBaseUrl) {
        this.key = key;
        this.defaultAppBaseUrl = defaultAppBaseUrl;
        this.defaultApiBaseUrl = defaultApiBaseUrl;
    }

    public String key() {
        return key;
    }

    public String defaultAppBaseUrl() {
        return defaultAppBaseUrl;
    }

    public String defaultApiBaseUrl() {
        return defaultApiBaseUrl;
    }

    public static TestEnvironment from(String value) {
        return Arrays.stream(values())
                .filter(environment -> environment.key.equalsIgnoreCase(value))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Unsupported TEST_ENV: " + value));
    }
}
