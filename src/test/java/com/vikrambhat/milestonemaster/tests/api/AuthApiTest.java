package com.vikrambhat.milestonemaster.tests.api;

import com.vikrambhat.milestonemaster.tests.assertions.ResponseAssertions;
import com.vikrambhat.milestonemaster.tests.config.TestConfig;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.restassured.response.Response;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.hamcrest.Matchers.notNullValue;

@Epic("Milestone Master")
@Feature("Authentication")
@Tag("api")
@Tag("auth")
@Tag("functional")
@Tag("regression")
class AuthApiTest {
    private final AuthApi authApi = new AuthApi(new ApiClient(TestConfig.get()));

    @Test
    void invalidLoginReturnsSafeUnauthorizedResponse() {
        String wrongPassword = "DefinitelyWrong123@";

        Response response = authApi.login("missing-user@example.com", wrongPassword)
                .then()
                .statusCode(401)
                .body("message", notNullValue())
                .extract()
                .response();

        ResponseAssertions.assertNoSensitiveEcho(response, wrongPassword);
    }

    @Test
    void blankLoginPayloadReturnsValidationErrors() {
        authApi.login(" ", " ")
                .then()
                .statusCode(400)
                .body("errors.email", notNullValue())
                .body("errors.password", notNullValue());
    }

    @Test
    void invalidEmailFormatReturnsValidationError() {
        authApi.login("not-an-email", "Simple123@")
                .then()
                .statusCode(400)
                .body("errors.email", notNullValue());
    }
}
