package de.check24.tests.ui.base;

import de.check24.tests.config.AllureManager;
import de.check24.ui.driver.Driver;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.extension.ExtendWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

    @ExtendWith(AllureManager.class)
    public abstract class BaseUITest {
    protected static final Logger log = LoggerFactory.getLogger(BaseUITest.class);

    @AfterEach
    public void tearDownDriver() {
        Driver.quitDriver();
        log.info("Driver closed");
    }
}
