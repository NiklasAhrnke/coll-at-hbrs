package de.hbrs.inf_se2_wise23_teamname_not_found.junitTests;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.RegistrationControl;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.PasswordDoesNotEqualConfirmException;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.PasswordDoesNotMatchRegexException;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.UserAlreadyExistsException;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.UsernameDoesNotMatchRegexException;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.ProvisionalUserDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.springframework.security.crypto.password.PasswordEncoder;

import static org.junit.jupiter.api.Assertions.*;

public class RegistrationControlTest {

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
    @InjectMocks
    private RegistrationControl registrationControl;
    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @DisplayName("RegistrationControls registerProvisionalUser throws UserAlreadyExistsException when user already exists")
    @Test
    public void testRegisterProvisionalUserAlreadyExists() {
        Mockito.when(userRepository.existsByUsername("user")).thenReturn(true);
        assertThrows(UserAlreadyExistsException.class, () -> registrationControl.registerProvisionalUser("user", "password", "password", "^[a-zA-Z]+$", "^[a-zA-Z]+$"));
    }

    @DisplayName("RegistrationControls registerProvisionalUser throws UsernameDoesNotMatchRegexException() when user does not match provided regex")
    @Test
    public void testRegisterProvisionalUserMatchRegex() {
        assertThrows(UsernameDoesNotMatchRegexException.class, () -> registrationControl.registerProvisionalUser("user", "password", "password", "wrongRegex", "^[a-zA-Z]+$"));
    }

    @DisplayName("RegistrationControls registerProvisionalUser PasswordDoesNotMatchRegexException() when password does not match provided regex")
    @Test
    public void testRegisterProvisionalPasswordMatchRegex() {
        assertThrows(PasswordDoesNotMatchRegexException.class, () -> registrationControl.registerProvisionalUser("user", "password", "password", "^[a-zA-Z]+$", "wrongRegex"));
    }

    @DisplayName("RegistrationControls registerProvisionalUser throws PasswordDoesNotEqualConfirmException when password does not match confirm password")
    @Test
    public void testRegisterProvisionalUserPasswordMatch() {
        Mockito.when(userRepository.existsByUsername("user")).thenReturn(false);
        assertThrows(PasswordDoesNotEqualConfirmException.class, () -> registrationControl.registerProvisionalUser("user", "password", "wrongpassword", "^[a-zA-Z]+$", "^[a-zA-Z]+$"));
    }

    @DisplayName("RegistrationControls registerProvisionalUser returns ProvisionalUserDTO correctly")
    @Test
    public void testRegisterProvisionalUserDTO() {
        Mockito.when(userRepository.existsByUsername("user")).thenReturn(false);
        ProvisionalUserDTO provisionalUserDTO = new ProvisionalUserDTO("user", "password");
        try {
            assertEquals(provisionalUserDTO, registrationControl.registerProvisionalUser("user", "password", "password", "^[a-zA-Z]+$", "^[a-zA-Z]+$"));
        }
        catch (UsernameDoesNotMatchRegexException | UserAlreadyExistsException | PasswordDoesNotEqualConfirmException | PasswordDoesNotMatchRegexException e) {
            fail();
        }
    }
}



