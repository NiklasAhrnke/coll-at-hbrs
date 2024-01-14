package de.hbrs.inf_se2_wise23_teamname_not_found.uiTests;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.AdvertisementRepository;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.Assert;

import java.time.Duration;

public class AdvertisementCreationTests extends RegisterAndLoginTests {
    @Autowired
    private AdvertisementRepository advertisementRepository;

    public AdvertisementCreationTests(FirefoxDriver driver) {
        super(driver);
    }

    @Test
    @Order(1)
    public void testCreateJobAdvertisements() {
        // Register and login as a company
        testRegisterAndLoginUnternehmen();

        // Create three job advertisements
        for (int i = 0; i < 3; i++) {
            // Navigate to the job advertisement creation page
            driver.get(getHost() + "/CreateAdvertisement");

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
            // wait until job advertisement form is loaded
            wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id=\"createAdvertisementButton\"]")));

            // Fill in the required fields for the job advertisement
            driver.findElement(By.xpath("//*[@id=\"jobTitleTextField\"]/input")).sendKeys("Job Title " + i);
            driver.findElement(By.xpath("//*[@id=\"workHoursTextField\"]/input")).sendKeys("40");
            driver.findElement(By.xpath("//*[@id=\"qualificationsTextArea\"]/textarea")).sendKeys("Qualifications " + i);
            driver.findElement(By.xpath("//*[@id=\"workDescriptionTextArea\"]/textarea")).sendKeys("Work Description " + i);
            driver.findElement(By.xpath("//*[@id=\"benefitsTextArea\"]/textarea")).sendKeys("Benefits " + i);
            driver.findElement(By.xpath("//*[@id=\"salaryTextField\"]/input")).sendKeys("1000"); // Min wage
            driver.findElement(By.xpath("//*[@id=\"salaryTextField\"]/input")).sendKeys("2000"); // Max wage
            new Select(driver.findElement(By.xpath("//*[@id=\"advertisementTypeComboBox\"]"))).selectByIndex(i); // Type of advertisement

            // Submit the form to create the job advertisement
            driver.findElement(By.xpath("//*[@id=\"createAdvertisementButton\"]")).click();

            // wait until the main page is loaded again
            wait.until(ExpectedConditions.not(ExpectedConditions.urlContains("/CreateAdvertisement")));

            // Verify that the job advertisements were created successfully
            Assert.notNull(advertisementRepository.findAdvertisementsByTitleContains("Job Title " + i), "Job advertisement was not created successfully");
        }

    }
}