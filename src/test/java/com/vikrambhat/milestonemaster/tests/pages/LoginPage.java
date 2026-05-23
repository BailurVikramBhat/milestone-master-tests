package com.vikrambhat.milestonemaster.tests.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public final class LoginPage {
    private final Page page;

    public LoginPage(Page page) {
        this.page = page;
    }

    public void open() {
        page.navigate("/login");
    }

    public void assertLoaded() {
        assertThat(page).hasURL(Pattern.compile(".*/login$"));
        assertThat(page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Welcome back"))).isVisible();
    }

    public void assertExpectedCopy() {
        assertLoaded();
        assertThat(page.getByText("Milestone Master").first()).isVisible();
        assertThat(page.getByText("Enterprise grade task management designed for high-velocity teams.")).isVisible();
        assertThat(page.getByText("Align your strategies, streamline workflows and ship faster.")).isVisible();
        assertThat(page.getByText("Sign in to continue managing your milestones.")).isVisible();
        assertThat(emailInput()).isVisible();
        assertThat(passwordInput()).isVisible();
        assertThat(page.getByText("Remember me for 30 days")).isVisible();
        assertThat(signInButton()).isVisible();
    }

    public void submit() {
        signInButton().click();
    }

    public void login(String email, String password) {
        emailInput().fill(email);
        passwordInput().fill(password);
        submit();
    }

    public void fillEmail(String email) {
        emailInput().fill(email);
    }

    public void assertRequiredValidation() {
        Locator requiredMessages = page.getByText("Required");
        assertThat(requiredMessages.first()).isVisible();
        org.assertj.core.api.Assertions.assertThat(requiredMessages.count()).isGreaterThanOrEqualTo(2);
    }

    public void assertInvalidEmailValidation() {
        assertThat(page.getByText("Enter a valid email address")).isVisible();
    }

    public void assertInvalidCredentialsFeedback() {
        assertThat(page.getByText("Invalid email or password")).isVisible();
    }

    private Locator emailInput() {
        return page.getByPlaceholder("Enter your email");
    }

    private Locator passwordInput() {
        return page.locator("xpath=//input[@type='password']");
    }

    private Locator signInButton() {
        return page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Sign In"));
    }
}
