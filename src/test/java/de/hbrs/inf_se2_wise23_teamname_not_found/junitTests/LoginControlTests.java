package de.hbrs.inf_se2_wise23_teamname_not_found.junitTests;

import com.github.mvysny.kaributesting.v10.MockVaadin;
import com.github.mvysny.kaributesting.v10.Routes;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.LoginControl;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.PasswordDoesNotMatchException;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.UserDeprecatedException;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.UserNotFoundException;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.*;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.*;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class LoginControlTests {

    private static Routes routes;

    @Mock
    private UserRepository userRepository;
    @Mock
    private CompanyRepository companyRepository;
    @Mock
    private StudentRepository studentRepository;
    @Mock
    private ContactRepository contactRepository;
    @Mock
    private AddressRepository addressRepository;
    @Mock
    private CurriculumVitaeRepository curriculumVitaeRepository;
    @Mock
    private PasswordEncoder passwordEncoder;
    private User user;
    private LoginControl loginControl;

    @BeforeAll
    public static void createRoutes() {
        // initialize routes only once, to avoid view auto-detection before every test and to speed up the tests
        routes = new Routes().autoDiscoverViews("com.vaadin.flow.demo");
    }

    @BeforeEach
    public void setup() {
        MockVaadin.setup(routes);
        loginControl = new LoginControl(userRepository, companyRepository, studentRepository, contactRepository, addressRepository, curriculumVitaeRepository, passwordEncoder);
        user = new User(new UUID(12, 12), "user", "password", "description", new byte[0], false, new Contact(), new Address());
    }

    @AfterEach
    public void tearDownVaadin() {
        MockVaadin.tearDown();
    }

    @DisplayName("LoginControl throws UserNotFoundException when user does not exist")
    @Test
    public void testUserNotFoundException() {
        Mockito.when(userRepository.existsByUsername("user")).thenReturn(false);
        assertThrows(UserNotFoundException.class, () -> loginControl.authenticate("user", "password"));
    }

    @DisplayName("LoginControl throws PasswordDoesNotMatchException when password does not match")
    @Test
    public void testPasswordDoesNotMatchException() {
        Mockito.when(userRepository.existsByUsername("user")).thenReturn(true);
        Mockito.when(userRepository.findUserByUsername("user")).thenReturn(user);
        Mockito.when(passwordEncoder.matches("wrongPassword", "password")).thenReturn(false);
        assertThrows(PasswordDoesNotMatchException.class, () -> loginControl.authenticate("user", "wrongPassword"));
    }

    @DisplayName("LoginControl throws UserDeprecatedException when user is depricated")
    @Test
    public void testUserDeprecatedException() {
        Mockito.when(userRepository.existsByUsername("user")).thenReturn(true);
        user.setDeprecated(true);
        Mockito.when(userRepository.findUserByUsername("user")).thenReturn(user);
        Mockito.when(passwordEncoder.matches("password", "password")).thenReturn(true);
        assertThrows(UserDeprecatedException.class, () -> loginControl.authenticate("user", "password"));
    }

    @DisplayName("LoginControl authenticate returns true when student user exists")
    @Test
    public void testAuthenticateStudent(){
        Mockito.when(userRepository.existsByUsername("user")).thenReturn(true);
        Mockito.when(userRepository.findUserByUsername("user")).thenReturn(user);
        Mockito.when(passwordEncoder.matches("password", "password")).thenReturn(true);
        user.setDeprecated(false);
        Mockito.when(contactRepository.findContactByContactId(Mockito.any())).thenReturn(new Contact());
        Mockito.when(addressRepository.findAddressByAddressId(Mockito.any())).thenReturn(new Address());
        Mockito.when(studentRepository.existsByUserUserId(Mockito.any())).thenReturn(true);
        Mockito.when(studentRepository.findStudentByUser_UserId(Mockito.any())).thenReturn(new Student());
        try {
            assertTrue(loginControl.authenticate("user", "password"));
        }
        catch (UserNotFoundException | PasswordDoesNotMatchException | UserDeprecatedException e) {
            fail();
        }
    }

    @DisplayName("LoginControl authenticate returns true when company user exists")
    @Test
    public void testAuthenticateCompany(){
        Mockito.when(userRepository.existsByUsername("user")).thenReturn(true);
        Mockito.when(userRepository.findUserByUsername("user")).thenReturn(user);
        Mockito.when(passwordEncoder.matches("password", "password")).thenReturn(true);
        user.setDeprecated(false);
        Mockito.when(contactRepository.findContactByContactId(Mockito.any())).thenReturn(new Contact());
        Mockito.when(addressRepository.findAddressByAddressId(Mockito.any())).thenReturn(new Address());
        Mockito.when(studentRepository.existsByUserUserId(Mockito.any())).thenReturn(false);
        Mockito.when(companyRepository.findCompanyByUser(Mockito.any())).thenReturn(new Company());
        try {
            assertTrue(loginControl.authenticate("user", "password"));
        }
        catch (UserNotFoundException | PasswordDoesNotMatchException | UserDeprecatedException e) {
            fail();
        }
    }

}
