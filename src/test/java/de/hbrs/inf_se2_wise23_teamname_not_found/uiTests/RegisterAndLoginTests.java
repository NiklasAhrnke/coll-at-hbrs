package de.hbrs.inf_se2_wise23_teamname_not_found.uiTests;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.InfSe2Wise23TeamnameNotFoundApplication;
import io.github.bonigarcia.seljup.SeleniumJupiter;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.time.Duration;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;


@ExtendWith(SeleniumJupiter.class)
@ActiveProfiles("local")
@SpringBootTest(
        classes = InfSe2Wise23TeamnameNotFoundApplication.class,
        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT
)
public class RegisterAndLoginTests {
    protected final String username = "testStudent" + new Random().nextInt(Integer.MAX_VALUE);
    protected final String email = username + "@inf.h-brs.de";
    protected final String password = "test"+ new Random().nextInt(Integer.MAX_VALUE) + "!";

    protected final WebDriver driver;

    public RegisterAndLoginTests(FirefoxDriver driver) {
        this.driver = driver;
    }

    @Value("${local.server.port}")
    private Integer port;

    protected String getHost() {
        return "http://localhost:" + port;
    }

    @Test
    @Order(1)
    public void testRegisterAndLoginStudent() {
        String host = getHost();
        driver.get(host+"/register");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
        // wait until register form is loaded
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//vaadin-password-field[2]/input")));

        // enter username
        driver.findElement(By.xpath("//vaadin-radio-group/vaadin-radio-button[1]/input")).click();

        // enter username
        driver.findElement(By.xpath("//vaadin-text-field/input")).sendKeys(username);

        // enter password
        driver.findElement(By.xpath("//vaadin-password-field[1]/input")).sendKeys(password);

        // enter password again
        driver.findElement(By.xpath("//vaadin-password-field[2]/input")).sendKeys(password);

        // click register button
        driver.findElement(By.xpath("//vaadin-vertical-layout/vaadin-form-layout/vaadin-button")).click();

        // wait until student information form is loaded
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//vaadin-text-field[9]/input")));

        // fill in student information (first name, last name, email, address)
        // enter first name
        driver.findElement(By.xpath("//vaadin-text-field[1]/input")).sendKeys("Test");
        // enter last name
        driver.findElement(By.xpath("//vaadin-text-field[2]/input")).sendKeys("Student");
        // enter PLZ
        driver.findElement(By.xpath("//vaadin-text-field[5]/input")).sendKeys("12345");
        // enter city
        driver.findElement(By.xpath("//vaadin-text-field[6]/input")).sendKeys("TestCity");
        // enter street
        driver.findElement(By.xpath("//vaadin-text-field[7]/input")).sendKeys("TestStreet");
        // enter house number
        driver.findElement(By.xpath("//vaadin-text-field[8]/input")).sendKeys("1");
        // enter email
        driver.findElement(By.xpath("//vaadin-text-field[9]/input")).sendKeys(email);
        // press submit button
        driver.findElement(By.xpath("//vaadin-button[1]")).click();

        // wait until login form is loaded
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//vaadin-vertical-layout/vaadin-login-form/vaadin-login-form-wrapper/form/vaadin-button")));

        // enter username
        driver.findElement(By.xpath("//vaadin-vertical-layout/vaadin-login-form/vaadin-login-form-wrapper/form/vaadin-text-field/input")).sendKeys(username);

        // enter password
        driver.findElement(By.xpath("//vaadin-password-field[1]/input")).sendKeys(password);

        // click login button
        driver.findElement(By.xpath("//vaadin-login-form-wrapper/form/vaadin-button")).click();

        // wait until login is completed
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//vaadin-vertical-layout/vaadin-horizontal-layout[2]/vaadin-vertical-layout[1]")));

        assertEquals(host + "/", driver.getCurrentUrl());
    }

    @Test
    @Order(2)
    public void testRegisterAndLoginUnternehmen() {
        String host = getHost();
        driver.get(host+"/register");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
        // wait until register form is loaded
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//vaadin-password-field[2]/input")));

        // enter username
        driver.findElement(By.xpath("//vaadin-radio-group/vaadin-radio-button[2]/input")).click();

        // enter username
        driver.findElement(By.xpath("//vaadin-text-field/input")).sendKeys(username);

        // enter password
        driver.findElement(By.xpath("//vaadin-password-field[1]/input")).sendKeys(password);

        // enter password again
        driver.findElement(By.xpath("//vaadin-password-field[2]/input")).sendKeys(password);

        // click register button
        driver.findElement(By.xpath("//vaadin-vertical-layout/vaadin-form-layout/vaadin-button")).click();

        // wait until student information form is loaded
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//vaadin-text-field[9]/input")));

        // fill in student information (first name, last name, email, address)
        // enter first name
        driver.findElement(By.xpath("//vaadin-text-field[1]/input")).sendKeys("Test");
        // enter last name
        driver.findElement(By.xpath("//vaadin-text-field[2]/input")).sendKeys("Student");
        // enter PLZ
        driver.findElement(By.xpath("//vaadin-text-field[5]/input")).sendKeys("12345");
        // enter city
        driver.findElement(By.xpath("//vaadin-text-field[6]/input")).sendKeys("TestCity");
        // enter street
        driver.findElement(By.xpath("//vaadin-text-field[7]/input")).sendKeys("TestStreet");
        // enter house number
        driver.findElement(By.xpath("//vaadin-text-field[8]/input")).sendKeys("1");
        // enter email
        driver.findElement(By.xpath("//vaadin-text-field[9]/input")).sendKeys(email);
        // press submit button
        driver.findElement(By.xpath("//vaadin-button[1]")).click();

        // wait until main page is loaded
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("vaadin-icon[icon=\"lumo:bell\"]")));

        assertEquals(host + "/", driver.getCurrentUrl());
    }
}
