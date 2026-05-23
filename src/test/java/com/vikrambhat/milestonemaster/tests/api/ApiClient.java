package com.vikrambhat.milestonemaster.tests.api;

import com.vikrambhat.milestonemaster.tests.config.TestConfig;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

public final class ApiClient {
    private final TestConfig config;

    public ApiClient(TestConfig config) {
        this.config = config;
    }

    public RequestSpecification apiSpec() {
        return new RequestSpecBuilder()
                .setBaseUri(config.apiBaseUrl())
                .setRelaxedHTTPSValidation()
                .setContentType("application/json")
                .setAccept("application/json")
                .build();
    }

    public RequestSpecification backendSpec() {
        return new RequestSpecBuilder()
                .setBaseUri(config.backendBaseUrl())
                .setRelaxedHTTPSValidation()
                .setAccept("application/json")
                .build();
    }
}
