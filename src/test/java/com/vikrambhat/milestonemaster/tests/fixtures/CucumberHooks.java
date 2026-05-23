package com.vikrambhat.milestonemaster.tests.fixtures;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class CucumberHooks {
    @Before("@ui")
    public void startBrowser() {
        BrowserSession.start();
    }

    @After("@ui")
    public void stopBrowser(Scenario scenario) {
        BrowserSession.stop(scenario);
    }
}
