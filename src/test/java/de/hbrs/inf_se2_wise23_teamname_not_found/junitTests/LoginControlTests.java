package de.hbrs.inf_se2_wise23_teamname_not_found.junitTests;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.LoginControl;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.PasswordDoesNotMatchException;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.UserDeprecatedException;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.UserNotFoundException;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.*;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class LoginControlTests {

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

    @BeforeEach
    public void setup() {
        loginControl = new LoginControl(userRepository, companyRepository, studentRepository, contactRepository, addressRepository, curriculumVitaeRepository, passwordEncoder);
        user = new User(new UUID(12, 12), "user", "password", "description", new byte[0], false, null, null);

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

}
