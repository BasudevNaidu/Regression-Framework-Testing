package hooks;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import factory.DriverFactory;
import utils.ScreenshotUtil;

public class Hooks {

    @Before
    public void setup() {
        DriverFactory.initDriver();
        DriverFactory.getDriver().get("https://www.saucedemo.com/");
    }

    @After
    public void tearDown(Scenario scenario) {

        if (scenario.isFailed()) {
            byte[] screenshot = ScreenshotUtil.captureScreenshot();
            scenario.attach(screenshot, "image/png", "Failure Screenshot");
        }

        DriverFactory.getDriver().quit();
    }
}
