package com.rubensfaria.bankqa.steps;

import com.rubensfaria.bankqa.context.TestContext;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

public class Hooks {

    private final TestContext context;

    public Hooks(TestContext context) {
        this.context = context;
    }

    @After
    public void tearDown(Scenario scenario) {
        try {
            if (scenario.isFailed() && context.hasDriver()) {
                byte[] png = ((TakesScreenshot) context.driver()).getScreenshotAs(OutputType.BYTES);
                scenario.attach(png, "image/png", "Screenshot on failure");
            }
        } finally {
            context.quitDriver();
        }
    }
}
