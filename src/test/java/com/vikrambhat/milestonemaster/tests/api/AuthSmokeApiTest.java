package com.vikrambhat.milestonemaster.tests.api;

import com.vikrambhat.milestonemaster.tests.assertions.ResponseAssertions;
import com.vikrambhat.milestonemaster.tests.config.TestConfig;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import io.restassured.http.Cookies;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

@Epic("Milestone Master")
@Feature("Authentication")
@Tag("api")
@Tag("auth")
@Tag("smoke")
class AuthSmokeApiTest {
    private static final String AUTH_COOKIE = "MM_AUTH";

    private final TestConfig config = TestConfig.get();
    private final AuthApi authApi = new AuthApi(new ApiClient(config));

    @Test
    void smokeUserCanLoginReadProfileAndLogout() {
        Cookies cookies = authApi.login(config.smokeUserEmail(), config.smokeUserPassword())
                .then()
                .statusCode(200)
                .body("userId", notNullValue())
                .body("email", equalTo(config.smokeUserEmail()))
                .extract()
                .detailedCookies();

        authApi.me(cookies)
                .then()
                .statusCode(200)
                .body("email", equalTo(config.smokeUserEmail()))
                .body("fullName", notNullValue());

        ResponseAssertions.assertCookieCleared(authApi.logout(cookies).then().statusCode(200).extract().response(), AUTH_COOKIE);
    }
}
