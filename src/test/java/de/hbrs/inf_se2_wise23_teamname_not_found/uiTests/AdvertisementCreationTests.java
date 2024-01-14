package de.hbrs.inf_se2_wise23_teamname_not_found.uiTests;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.AdvertisementRepository;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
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
            driver.findElement(By.xpath("//*[@id=\"minSalaryTextField\"]/input")).sendKeys("1000"); // Min wage
            driver.findElement(By.xpath("//*[@id=\"maxSalaryTextField\"]/input")).sendKeys("2000"); // Max wage

            // Set employment type
            WebElement employmentType = driver.findElement(By.xpath("//*[@id=\"employmentTypeComboBox\"]/input"));
            employmentType.click(); // click on the combo box
            for (int j = 0; j <= i; j++) {
                employmentType.sendKeys(Keys.ARROW_DOWN); // press the arrow down key the required number of times
            }
            employmentType.sendKeys(Keys.ENTER);

            // Set starts at value
            WebElement startsAt = driver.findElement(By.xpath("//*[@id=\"startOffDatePicker\"]/input"));
            startsAt.sendKeys("1/1/2025\n");
            startsAt.sendKeys(Keys.ENTER);

            // Select type of advertisement
            WebElement comboBox = driver.findElement(By.xpath("//*[@id=\"advertisementTypeComboBox\"]/input"));
            comboBox.click(); // click on the combo box
            for (int j = 0; j <= i; j++) {
                comboBox.sendKeys(Keys.ARROW_DOWN); // press the arrow down key the required number of times
            }
            comboBox.sendKeys(Keys.ENTER); // confirm the selection with the enter key

            // Submit the form to create the job advertisement
            driver.findElement(By.xpath("//*[@id=\"createAdvertisementButton\"]")).click();

            // wait until the main page is loaded again
            wait.until(ExpectedConditions.not(ExpectedConditions.urlContains("/CreateAdvertisement")));

            // Verify that the job advertisements were created successfully
            Assert.notNull(advertisementRepository.findAdvertisementsByTitleContains("Job Title " + i), "Job advertisement was not created successfully");
        }

    }
}