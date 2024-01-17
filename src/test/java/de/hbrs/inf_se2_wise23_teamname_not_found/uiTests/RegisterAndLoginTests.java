package de.hbrs.inf_se2_wise23_teamname_not_found.uiTests;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.InfSe2Wise23TeamnameNotFoundApplication;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.UserRepository;
import io.github.bonigarcia.seljup.SeleniumJupiter;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.extension.ExtendWith;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import java.security.SecureRandom;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;


@ExtendWith(SeleniumJupiter.class)
@ActiveProfiles("uitests")
@SpringBootTest(
        classes = InfSe2Wise23TeamnameNotFoundApplication.class,
        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT
)
public class RegisterAndLoginTests {
    SecureRandom random = new SecureRandom();
    protected String username = "";
    protected String email = "";
    protected String password = "";

    @Autowired
    protected UserRepository userRepository;

    @BeforeEach
    public void setup() {
        username = "testUser" + random.nextInt(0, Integer.MAX_VALUE);
        email = username + "@h-brs.de";
        password = "test" + random.nextInt(0, Integer.MAX_VALUE) + "!";
    }

    @AfterEach
    public void teardown() {
        var user = userRepository.findUserByUsername(username);
        user.setDeprecated(true);
        userRepository.save(user);

        username = "";
        email = "";
        password = "";
    }

    protected final WebDriver driver;

    public RegisterAndLoginTests(FirefoxDriver driver) {
        this.driver = driver;
    }

    @Value("${local.server.port}")
    private Integer port;

    protected String getHost() {
        return "http://localhost:" + port;
    }


    @Order(1)
    protected void testRegisterStudent() {
        String host = getHost();
        driver.get(host + "/register");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
        // wait until register form is loaded
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//vaadin-password-field[2]/input")));

        // enter username
        driver.findElement(By.xpath("//*[@id=\"usernameTextField\"]/input")).click();

        // enter username
        driver.findElement(By.xpath("//*[@id=\"usernameTextField\"]/input")).sendKeys(username);

        // enter password
        driver.findElement(By.xpath("//*[@id=\"passwordPasswordField\"]/input")).sendKeys(password);

        // enter password again
        driver.findElement(By.xpath("//*[@id=\"confirmPasswordPasswordField\"]/input")).sendKeys(password);

        // click register button
        driver.findElement(By.xpath("//*[@id=\"registerButton\"]")).click();

        // wait until student information form is loaded
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//*[@id=\"saveButton\"]")));

        // fill in student information (first name, last name, email, address)
        // enter first name
        driver.findElement(By.xpath("//*[@id=\"firstnameTextField\"]/input")).sendKeys("Test");
        // enter last name
        driver.findElement(By.xpath("//*[@id=\"lastnameTextField\"]/input")).sendKeys("Student");
        // enter study program
        driver.findElement(By.xpath("//*[@id=\"studyProgrammeTextField\"]/input")).sendKeys("TestStudyProgram");
        // enter birthday
        WebElement birthday = driver.findElement(By.xpath("//*[@id=\"dateOfBirthDatePicker\"]/input"));
        birthday.sendKeys("1/1/2000\n");
        birthday.sendKeys(Keys.ENTER);
        // enter Matrikelnummer
        driver.findElement(By.xpath("//*[@id=\"matriculationNumberTextField\"]/input")).sendKeys(random.nextInt(1000000, 9999999) + "");
        // enter description
        driver.findElement(By.xpath("//*[@id=\"descriptionTextArea\"]/textarea")).sendKeys("TestDescription");
        // enter PLZ
        driver.findElement(By.xpath("//*[@id=\"zipcodeTextField\"]/input")).sendKeys("12345");
        // enter city
        driver.findElement(By.xpath("//*[@id=\"cityTextField\"]/input")).sendKeys("TestCity");
        // enter street
        driver.findElement(By.xpath("//*[@id=\"streetTextField\"]/input")).sendKeys("TestStreet");
        // enter house number
        driver.findElement(By.xpath("//*[@id=\"houseNumberTextField\"]/input")).sendKeys("1");
        // enter email
        driver.findElement(By.xpath("//*[@id=\"emailTextField\"]/input")).sendKeys(email);
        // enter phone number
        driver.findElement(By.xpath("//*[@id=\"telephoneTextField\"]/input")).sendKeys("0178589490654");
        // press submit button
        driver.findElement(By.xpath("//*[@id=\"saveButton\"]")).click();

        // wait until main page is loaded
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("vaadin-icon[icon=\"lumo:bell\"]")));

        assertEquals(host + "/", driver.getCurrentUrl());
    }


    @Order(2)
    protected void testRegisterCompany() {
        String host = getHost();
        driver.get(host + "/register");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
        // wait until register form is loaded
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//vaadin-password-field[2]/input")));

        // select company account type
        driver.findElement(By.xpath("//*[@id=\"accountTypeRadioButtonGroup\"]/vaadin-radio-button[2]/input")).click();

        // enter username
        driver.findElement(By.xpath("//*[@id=\"usernameTextField\"]/input")).click();

        // enter username
        driver.findElement(By.xpath("//*[@id=\"usernameTextField\"]/input")).sendKeys(username);

        // enter password
        driver.findElement(By.xpath("//*[@id=\"passwordPasswordField\"]/input")).sendKeys(password);

        // enter password again
        driver.findElement(By.xpath("//*[@id=\"confirmPasswordPasswordField\"]/input")).sendKeys(password);

        // click register button
        driver.findElement(By.xpath("//*[@id=\"registerButton\"]")).click();

        // wait until company information form is loaded
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//vaadin-text-field[9]/input")));

        // enter name
        driver.findElement(By.xpath("//*[@id=\"companyNameTextField\"]/input")).sendKeys("Test Company");
        // enter branch of industry
        driver.findElement(By.xpath("//*[@id=\"industryTextField\"]/input")).sendKeys("Test Branch");
        // enter description
        driver.findElement(By.xpath("//*[@id=\"descriptionTextArea\"]/textarea")).sendKeys("TestDescription");
        // enter PLZ
        driver.findElement(By.xpath("//*[@id=\"zipcodeTextField\"]/input")).sendKeys("12345");
        // enter city
        driver.findElement(By.xpath("//*[@id=\"cityTextField\"]/input")).sendKeys("TestCity");
        // enter street
        driver.findElement(By.xpath("//*[@id=\"streetTextField\"]/input")).sendKeys("TestStreet");
        // enter house number
        driver.findElement(By.xpath("//*[@id=\"houseNumberTextField\"]/input")).sendKeys("1");
        // enter email
        driver.findElement(By.xpath("//*[@id=\"emailTextField\"]/input")).sendKeys(email);
        // enter phone number
        driver.findElement(By.xpath("//*[@id=\"telephoneTextField\"]/input")).sendKeys("0178589490654");
        // enter social media links
        driver.findElement(By.xpath("//*[@id=\"socialMediaLinkedInTextField\"]/input")).sendKeys("https://linkedin.com");
        driver.findElement(By.xpath("//*[@id=\"socialMediaXingTextField\"]/input")).sendKeys("https://xing.com");
        driver.findElement(By.xpath("//*[@id=\"socialMediaXTextField\"]/input")).sendKeys("https://x.com");
        driver.findElement(By.xpath("//*[@id=\"socialMediaInstagramTextField\"]/input")).sendKeys("https://instagram.com");
        driver.findElement(By.xpath("//*[@id=\"socialMediaFacebookTextField\"]/input")).sendKeys("https://facebook.com");
        driver.findElement(By.xpath("//*[@id=\"socialMediaTikTokTextField\"]/input")).sendKeys("https://tiktok.com");
        // press submit button
        driver.findElement(By.xpath("//*[@id=\"saveButton\"]")).click();

        // wait until main page is loaded
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("vaadin-icon[icon=\"lumo:bell\"]")));

        assertEquals(host + "/companyMainView", driver.getCurrentUrl());
    }

    @Order(3)
    protected void testLoginStudent() {
        testRegisterStudent();

        // logout
        driver.findElement(By.cssSelector("vaadin-icon[icon=\"lumo:arrow-right\"]")).click();
        // confirm modal
        driver.findElement(By.xpath("//vaadin-dialog-overlay//vaadin-button[1]")).click();

        String host = getHost();
        driver.get(host + "/login");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
        // wait until login form is loaded
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//vaadin-password-field/input")));

        // enter username
        driver.findElement(By.xpath("//vaadin-text-field/input")).sendKeys(username);

        // enter password
        driver.findElement(By.xpath("//vaadin-password-field/input")).sendKeys(password);

        // click login button
        driver.findElement(By.xpath("//vaadin-button")).click();

        // wait until main page is loaded
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("vaadin-icon[icon=\"lumo:bell\"]")));

        assertEquals(host + "/", driver.getCurrentUrl());
    }

    @Order(4)
    protected void testLoginCompany() {
        testRegisterCompany();

        // logout
        driver.findElement(By.cssSelector("vaadin-icon[icon=\"lumo:arrow-right\"]")).click();
        // confirm modal
        driver.findElement(By.xpath("//vaadin-dialog-overlay//vaadin-button[1]")).click();

        String host = getHost();
        driver.get(host + "/login");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
        // wait until login form is loaded
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//vaadin-password-field/input")));

        // enter username
        driver.findElement(By.xpath("//vaadin-text-field/input")).sendKeys(username);

        // enter password
        driver.findElement(By.xpath("//vaadin-password-field/input")).sendKeys(password);

        // click login button
        driver.findElement(By.xpath("//vaadin-button")).click();

        // wait until main page is loaded
        wait.until(ExpectedConditions.presenceOfElementLocated(By.cssSelector("vaadin-icon[icon=\"lumo:bell\"]")));

        assertEquals(host + "/companyMainView", driver.getCurrentUrl());
    }
}
