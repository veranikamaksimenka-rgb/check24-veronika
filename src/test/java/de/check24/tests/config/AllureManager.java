package de.check24.tests.config;

import de.check24.ui.driver.Driver;
import io.qameta.allure.Allure;
import org.junit.jupiter.api.extension.AfterTestExecutionCallback;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import java.io.ByteArrayInputStream;

public class AllureManager implements AfterTestExecutionCallback {

    @Override
    public void afterTestExecution(ExtensionContext context) {
        if (context.getExecutionException().isPresent()) {
            Object driverInstance = Driver.getDriver();

            if (driverInstance instanceof TakesScreenshot) {
                byte[] screenshot = ((TakesScreenshot) driverInstance).getScreenshotAs(OutputType.BYTES);

                Allure.addAttachment("Скриншот при падении", new ByteArrayInputStream(screenshot));
            }
        }
    }
}
