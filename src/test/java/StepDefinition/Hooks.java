package StepDefinition;

import java.io.IOException;

import com.aventstack.extentreports.*;

import TestComponent.BaseTest;
import Utils.ExtentReporterNG;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks extends BaseTest {

    ExtentReports extent = ExtentReporterNG.getReportObject();
    ExtentTest test;

    @Before
    public void beforeScenario(Scenario scenario) {
        test = extent.createTest(scenario.getName());
    }

    @After
    public void afterScenario(Scenario scenario) throws IOException {

        String path = getScreenshot(scenario.getName());

        test.addScreenCaptureFromPath(path);
        test.pass("Screenshot attached");

        extent.flush();
        driver.quit();
    }
}
