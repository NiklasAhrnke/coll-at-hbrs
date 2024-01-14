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
public class StudentProfileDeletionTest extends RegisterAndLoginTests {

    public StudentProfileDeletionTest(FirefoxDriver driver) {
        super(driver);
    }

    @Test
    @Order(1)
    public void testStudentProfileDeletion() {
        // Register and login as a student
        testRegisterAndLoginStudent();

        // Navigate to the profile settings view
        driver.get(getHost() + "/alleEinstellungen");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
        // wait until deactivate button is loaded
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id=\"deactivateButton\"]")));

        // Click deactivate button
        driver.findElement(By.xpath("//*[@id=\"deactivateButton\"]")).click();

        // wait until the confirmation modal is loaded
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id=\"deleteButton\"]")));

        // Click confirm button on the modal
        driver.findElement(By.xpath("//*[@id=\"deleteButton\"]")).click();

        // wait until the login page is loaded
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//vaadin-button[@part=\"vaadin-login-submit\"]")));

        // Verify that the company profile was deactivated successfully
        // This can be done by checking if the current URL is the login page
        assertEquals(getHost() + "/login", driver.getCurrentUrl());
    }
}