package com.vikrambhat.milestonemaster.tests.assertions;

import io.restassured.response.Response;

import static org.assertj.core.api.Assertions.assertThat;

public final class ResponseAssertions {
    private ResponseAssertions() {
    }

    public static void assertNoSensitiveEcho(Response response, String secret) {
        assertThat(response.asString()).doesNotContain(secret);
    }

    public static void assertCookieCleared(Response response, String cookieName) {
        String setCookieHeader = response.getHeader("Set-Cookie");
        assertThat(setCookieHeader)
                .as("Expected logout to emit a Set-Cookie header")
                .isNotBlank()
                .contains(cookieName)
                .contains("Max-Age=0");
    }
}
