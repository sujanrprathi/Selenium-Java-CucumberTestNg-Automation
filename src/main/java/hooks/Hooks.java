package hooks;

import drivers.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import io.qameta.allure.Allure;
import ru.yandex.qatools.ashot.AShot;
import ru.yandex.qatools.ashot.Screenshot;

import javax.imageio.ImageIO;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

public class Hooks {
    @Before
    public void setUp() {
        DriverFactory.initDriver();
        DriverFactory.getDriver().get("https://parabank.parasoft.com/parabank/index.htm");
    }

    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed()) {
            try {
                Screenshot screenshot = new AShot().takeScreenshot(DriverFactory.getDriver());
                ByteArrayOutputStream baos = new ByteArrayOutputStream();
                ImageIO.write(screenshot.getImage(), "PNG", baos);
                byte[] imageBytes = baos.toByteArray();
                Allure.addAttachment("Failure Screenshot", new ByteArrayInputStream(imageBytes));
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        DriverFactory.quitDriver();
    }

}
