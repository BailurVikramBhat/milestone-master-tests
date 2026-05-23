package com.vikrambhat.milestonemaster.tests.api;

import com.vikrambhat.milestonemaster.tests.config.TestConfig;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

@Epic("Milestone Master")
@Feature("Platform health")
@Tag("api")
@Tag("smoke")
class HealthApiTest {
    private final ApiClient apiClient = new ApiClient(TestConfig.get());

    @Test
    void healthEndpointIsAvailable() {
        given()
                .spec(apiClient.backendSpec())
                .when()
                .get("/actuator/health")
                .then()
                .statusCode(200)
                .body("status", equalTo("UP"));
    }
}
