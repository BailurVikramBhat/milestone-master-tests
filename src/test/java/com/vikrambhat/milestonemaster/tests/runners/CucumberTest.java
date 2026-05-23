package com.vikrambhat.milestonemaster.tests.runners;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.junit.platform.engine.Constants.FEATURES_PROPERTY_NAME;
import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;
import static io.cucumber.junit.platform.engine.Constants.PLUGIN_PROPERTY_NAME;

@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features")
@ConfigurationParameter(key = FEATURES_PROPERTY_NAME, value = "classpath:features")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "com.vikrambhat.milestonemaster.tests.steps,com.vikrambhat.milestonemaster.tests.fixtures")
@ConfigurationParameter(key = PLUGIN_PROPERTY_NAME, value = "pretty,summary,io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm")
public class CucumberTest {
}
