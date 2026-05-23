package com.vikrambhat.milestonemaster.tests.steps;

import com.vikrambhat.milestonemaster.tests.config.TestConfig;
import com.vikrambhat.milestonemaster.tests.fixtures.BrowserSession;
import com.vikrambhat.milestonemaster.tests.pages.DashboardPage;
import com.vikrambhat.milestonemaster.tests.pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AuthenticationSteps {
    private final TestConfig config = TestConfig.get();
    private LoginPage loginPage;
    private DashboardPage dashboardPage;

    @Given("I am on the login page")
    public void iAmOnTheLoginPage() {
        loginPage = new LoginPage(BrowserSession.page());
        loginPage.open();
    }

    @Then("the Milestone Master login copy is displayed")
    public void theMilestoneMasterLoginCopyIsDisplayed() {
        loginPage.assertExpectedCopy();
    }

    @When("I submit the login form without credentials")
    public void iSubmitTheLoginFormWithoutCredentials() {
        loginPage.submit();
    }

    @When("I submit the login form")
    public void iSubmitTheLoginForm() {
        loginPage.submit();
    }

    @When("I enter invalid email {string}")
    public void iEnterInvalidEmail(String email) {
        loginPage.fillEmail(email);
    }

    @When("I login with invalid credentials")
    public void iLoginWithInvalidCredentials() {
        loginPage.login("missing-user@example.com", "DefinitelyWrong123@");
    }

    @When("I login as the configured smoke user")
    public void iLoginAsTheConfiguredSmokeUser() {
        loginPage.login(config.smokeUserEmail(), config.smokeUserPassword());
    }

    @Then("I should see required credential validation")
    public void iShouldSeeRequiredCredentialValidation() {
        loginPage.assertRequiredValidation();
    }

    @Then("I should see invalid email validation")
    public void iShouldSeeInvalidEmailValidation() {
        loginPage.assertInvalidEmailValidation();
    }

    @Then("I should see invalid credentials feedback")
    public void iShouldSeeInvalidCredentialsFeedback() {
        loginPage.assertInvalidCredentialsFeedback();
    }

    @Then("the dashboard is displayed")
    public void theDashboardIsDisplayed() {
        dashboardPage = new DashboardPage(BrowserSession.page());
        dashboardPage.assertLoaded();
    }

    @When("I confirm logout")
    public void iConfirmLogout() {
        dashboardPage.confirmLogout();
    }

    @Then("I should be back on the login page")
    public void iShouldBeBackOnTheLoginPage() {
        loginPage = new LoginPage(BrowserSession.page());
        loginPage.assertLoaded();
    }
}
