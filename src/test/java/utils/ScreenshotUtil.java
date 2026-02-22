package utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import factory.DriverFactory;

public class ScreenshotUtil {

    public static byte[] captureScreenshot() {
        TakesScreenshot ts = (TakesScreenshot) DriverFactory.getDriver();
        return ts.getScreenshotAs(OutputType.BYTES);
    }
}
