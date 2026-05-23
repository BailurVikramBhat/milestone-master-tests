package com.vikrambhat.milestonemaster.tests.api;

import io.restassured.http.Cookies;
import io.restassured.response.Response;

import java.util.Map;

import static io.restassured.RestAssured.given;

public final class AuthApi {
    private final ApiClient apiClient;

    public AuthApi(ApiClient apiClient) {
        this.apiClient = apiClient;
    }

    public Response login(String email, String password) {
        return given()
                .spec(apiClient.apiSpec())
                .body(Map.of("email", email, "password", password))
                .when()
                .post("/auth/login");
    }

    public Cookies loginAndExtractCookies(String email, String password) {
        return login(email, password)
                .then()
                .statusCode(200)
                .extract()
                .detailedCookies();
    }

    public Response me(Cookies cookies) {
        return given()
                .spec(apiClient.apiSpec())
                .cookies(cookies)
                .when()
                .get("/me");
    }

    public Response logout(Cookies cookies) {
        return given()
                .spec(apiClient.apiSpec())
                .cookies(cookies)
                .when()
                .post("/auth/logout");
    }
}
