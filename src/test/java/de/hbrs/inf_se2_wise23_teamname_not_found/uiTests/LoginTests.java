package de.hbrs.inf_se2_wise23_teamname_not_found.uiTests;

import io.github.bonigarcia.seljup.SeleniumJupiter;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertEquals;

@ExtendWith(SeleniumJupiter.class)
public class LoginTests {


    @Test
    @Order(1)
    public void testRegisterAndLoginStudent(FirefoxDriver driver) {
        String username = "testStudent" + new Random().nextInt(Integer.MAX_VALUE);
        String password = "test"+ new Random().nextInt(Integer.MAX_VALUE) + "!";

        driver.get("http://localhost:8080/register");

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

        assertEquals("http://localhost:8080/profile/create", driver.getCurrentUrl());
    }
}
