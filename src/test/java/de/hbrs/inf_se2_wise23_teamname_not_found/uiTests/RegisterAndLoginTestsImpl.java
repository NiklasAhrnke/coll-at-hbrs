package de.hbrs.inf_se2_wise23_teamname_not_found.uiTests;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.CompanyRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.StudentRepository;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.Assert;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class RegisterAndLoginTestsImpl extends RegisterAndLoginTests {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CompanyRepository companyRepository;

    public RegisterAndLoginTestsImpl(FirefoxDriver driver) {
        super(driver);
    }

    @Test
    @Override
    protected void testRegisterStudent() {
        super.testRegisterStudent();

        // Assert that a company with the given username exists in the database
        Assert.isTrue(studentRepository.findAll().stream()
                        .anyMatch(student -> student.getUser().getUsername().equals(username)),
                "Student with username " + username + " does not exist in the database");
        assertNotNull(userRepository.findUserByUsername(username));
    }

    @Test
    @Override
    protected void testRegisterCompany() {
        super.testRegisterCompany();

        // Assert that a company with the given username exists in the database
        Assert.isTrue(companyRepository.findAll().stream()
                        .anyMatch(company -> company.getUser().getUsername().equals(username)),
                "Company with username " + username + " does not exist in the database");
        assertNotNull(userRepository.findUserByUsername(username));
    }

    @Test
    @Override
    protected void testLoginStudent() {
        super.testLoginStudent();
    }

    @Test
    @Override
    protected void testLoginCompany() {
        super.testLoginCompany();
    }
}