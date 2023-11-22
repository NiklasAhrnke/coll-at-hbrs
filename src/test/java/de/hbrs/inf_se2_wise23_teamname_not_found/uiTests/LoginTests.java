package de.hbrs.inf_se2_wise23_teamname_not_found.uiTests;

import io.github.bonigarcia.seljup.SeleniumJupiter;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.firefox.FirefoxDriver;
@ExtendWith(SeleniumJupiter.class)
public class LoginTests {

    @Test
    public void testLogin(FirefoxDriver driver) {
        driver.get("http://localhost:8080");
    }
}
