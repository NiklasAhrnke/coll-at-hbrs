package de.hbrs.inf_se2_wise23_teamname_not_found.uiTests;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.InfSe2Wise23TeamnameNotFoundApplication;
import io.github.bonigarcia.seljup.SeleniumJupiter;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(SeleniumJupiter.class)
@ActiveProfiles("uitests")
@SpringBootTest(
        classes = InfSe2Wise23TeamnameNotFoundApplication.class,
        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT
)
public class CompanyProfileViewTest extends RegisterAndLoginTests {

    public CompanyProfileViewTest(FirefoxDriver driver) {
        super(driver);
    }

    @Test
    @Order(1)
    public void testCompanyProfileView() {
        // Register and login as a company
        testRegisterAndLoginUnternehmen();

        // Navigate to the profile view
        driver.get(getHost() + "/company");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
        // wait until profile view is loaded
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//vaadin-vertical-layout")));

        // Verify that the company's name is visible
        WebElement nameElement = driver.findElement(By.xpath("//vaadin-text-field[@id='companyNameTextField']/input"));
        String name = nameElement.getAttribute("value");
        assertEquals("Test Company", name, "Company's name is not visible on the profile view");
    }
}