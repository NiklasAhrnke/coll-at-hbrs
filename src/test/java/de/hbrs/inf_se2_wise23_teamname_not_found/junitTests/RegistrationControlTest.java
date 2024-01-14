package de.hbrs.inf_se2_wise23_teamname_not_found.junitTests;

import com.github.mvysny.kaributesting.v10.MockVaadin;
import com.github.mvysny.kaributesting.v10.Routes;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.RegistrationControl;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.*;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.ProvisionalUserDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.*;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.*;
import org.junit.jupiter.api.*;
import org.mockito.*;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;

public class RegistrationControlTest {

    private static Routes routes;
    @Spy
    private UserRepository userRepository;
    @Spy
    private CompanyRepository companyRepository;
    @Spy
    private StudentRepository studentRepository;
    @Spy
    private ContactRepository contactRepository;
    @Spy
    private AddressRepository addressRepository;
    @Spy
    private CurriculumVitaeRepository curriculumVitaeRepository;
    @Mock
    private PasswordEncoder passwordEncoder;
    @InjectMocks
    private RegistrationControl registrationControl;

    @BeforeAll
    public static void createRoutes() {
        // initialize routes only once, to avoid view auto-detection before every test and to speed up the tests
        routes = new Routes().autoDiscoverViews("com.vaadin.flow.demo");
    }
    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
        MockVaadin.setup(routes);
    }
    @AfterEach
    public void tearDownVaadin() {
        MockVaadin.tearDown();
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

    @DisplayName("registerStudent throws correct Exceptions when Regex not matched")
    @Test
    public void testRegisterStudentRegex() {
        assertThrows(FirstNameDoesNotMatchRegexException.class, () -> registrationControl.registerStudent(new ProvisionalUserDTO(), "wrongRegex1", "", "", null, "", "", null, "","","","","","",null));
        assertThrows(LastNameDoesNotMatchRegexException.class, () -> registrationControl.registerStudent(new ProvisionalUserDTO(), "name", "wrongRegex1","", null, "", "", null, "","","","","","",null));
        assertThrows(DegreeProgramDoesNotMatchRegexException.class, () -> registrationControl.registerStudent(new ProvisionalUserDTO(), "name", "lastname", "wrongRegex$", null, "", "", null, "","","","","","",null));
        assertThrows(DateOfBirthIsNullException.class, () -> registrationControl.registerStudent(new ProvisionalUserDTO(), "name", "lastname", "degreeProgramm", null, "", "", null, "","","","","","",null));
        assertThrows(RegistrationNumberDoesNotMatchRegexException.class, () -> registrationControl.registerStudent(new ProvisionalUserDTO(), "name", "lastname", "degreeProgramm", LocalDate.now().minusDays(1), "wrongRegex", "", null, "","","","","","",null));
        assertThrows(ZipCodeDoesNotMatchRegexException.class, () -> registrationControl.registerStudent(new ProvisionalUserDTO(), "name", "lastname", "degreeProgramm", LocalDate.now().minusDays(1), "1234567", "", null, "","","","","wrongRegex","",null));
        assertThrows(TownDoesNotMatchRegexException.class, () -> registrationControl.registerStudent(new ProvisionalUserDTO(), "name", "lastname", "degreeProgramm", LocalDate.now().minusDays(1), "1234567", "", null, "","","","","123","wrongRegex1",null));
        assertThrows(StreetDoesNotMatchRegexException.class, () -> registrationControl.registerStudent(new ProvisionalUserDTO(), "name", "lastname", "degreeProgramm", LocalDate.now().minusDays(1), "1234567", "", null, "","","wrongRegex1","","123","town",null));
        assertThrows(HouseNumberDoesNotMatchRegexException.class, () -> registrationControl.registerStudent(new ProvisionalUserDTO(), "name", "lastname", "degreeProgramm", LocalDate.now().minusDays(1), "1234567", "", null, "","","street","wrongRegex","123","town",null));
        assertThrows(EmailDoesNotMatchRegexException.class, () -> registrationControl.registerStudent(new ProvisionalUserDTO(), "name", "lastname", "degreeProgramm", LocalDate.now().minusDays(1), "1234567", "", null, "wrongRegex","","street","1","123","town",null));
        assertThrows(PhoneNumberDoesNotMatchRegexException.class, () -> registrationControl.registerStudent(new ProvisionalUserDTO(), "name", "lastname", "degreeProgramm", LocalDate.now().minusDays(1), "1234567", "", null, "example@email.com","wrongRegex","street","1","123","town",null));
    }

    @DisplayName("registerStudent throws RegistrationNumberAlreadyUsedException when RegistrationNumber already exists")
    @Test
    public void testRegisterStudentRegistrationNumberAlreadyUsedException() {
        Mockito.when(studentRepository.existsStudentByRegistrationNumber(1234567)).thenReturn(true);
        assertThrows(RegistrationNumberAlreadyUsedException.class, () -> registrationControl.registerStudent(new ProvisionalUserDTO(), "name", "lastname", "degreeProgramm", LocalDate.now().minusDays(1), "1234567", "", null, "example@email.com","123","street","1","123","town",null));
    }

    @DisplayName("registerStudent saves all entities correctly")
    @Test
    public void testRegisterStudent() {
        Mockito.when(studentRepository.existsStudentByRegistrationNumber(1234567)).thenReturn(false);
        try {
            registrationControl.registerStudent(new ProvisionalUserDTO(), "name", "lastname", "degreeProgramm", LocalDate.now().minusDays(1), "1234567", "", null, "example@email.com", "123", "street", "1", "123", "town", null);
            verify(contactRepository).save(any(Contact.class));
            verify(addressRepository).save(any(Address.class));
            verify(curriculumVitaeRepository).save(any(CurriculumVitae.class));
            verify(userRepository).save(any(User.class));
            verify(studentRepository).save(any(Student.class));
        } catch (RegistrationNumberAlreadyUsedException | FirstNameDoesNotMatchRegexException |
                 LastNameDoesNotMatchRegexException | DegreeProgramDoesNotMatchRegexException |
                 DateOfBirthIsNullException | ZipCodeDoesNotMatchRegexException | TownDoesNotMatchRegexException |
                 StreetDoesNotMatchRegexException | HouseNumberDoesNotMatchRegexException |
                 EmailDoesNotMatchRegexException | PhoneNumberDoesNotMatchRegexException |
                 RegistrationNumberDoesNotMatchRegexException e) {
            fail();
        }
    }

    @DisplayName("registerCompany throws correct Exceptions when Regex not matched")
    @Test
    public void testRegisterCompanyRegex(){
        assertThrows(CompanyDoesNotMatchRegexException.class, () -> registrationControl.registerCompany(new ProvisionalUserDTO(), "wrongRegex1", "", "", "", "","","","","","","","","","","",null));
        assertThrows(IndustryDoesNotMatchRegexException.class, () -> registrationControl.registerCompany(new ProvisionalUserDTO(), "name", "wrongRegex1", "", "", "","","","","","","","","","","",null));
        assertThrows(ZipCodeDoesNotMatchRegexException.class, () -> registrationControl.registerCompany(new ProvisionalUserDTO(), "name", "industry", "", "wrongRegex", "","","","","","","","","","","",null));
        assertThrows(TownDoesNotMatchRegexException.class, () -> registrationControl.registerCompany(new ProvisionalUserDTO(), "name", "industry", "", "123", "wrongRegex1","","","","","","","","","","",null));
        assertThrows(StreetDoesNotMatchRegexException.class, () -> registrationControl.registerCompany(new ProvisionalUserDTO(), "name", "industry", "", "123", "town","wrongRegex1","","","","","","","","","",null));
        assertThrows(HouseNumberDoesNotMatchRegexException.class, () -> registrationControl.registerCompany(new ProvisionalUserDTO(), "name", "industry", "", "123", "town","street","wrongRegex","","","","","","","","",null));
        assertThrows(EmailDoesNotMatchRegexException.class, () -> registrationControl.registerCompany(new ProvisionalUserDTO(), "name", "industry", "", "123", "town","street","1","wrongRegex","","","","","","","",null));
        assertThrows(PhoneNumberDoesNotMatchRegexException.class, () -> registrationControl.registerCompany(new ProvisionalUserDTO(), "name", "industry", "", "123", "town","street","1","example@email.com","wrongRegex","","","","","","",null));
    }

    @DisplayName("registerCompany saves all entities correctly")
    @Test
    public void testRegisterCompany() {
        try {
            registrationControl.registerCompany(new ProvisionalUserDTO(), "name", "industry", "", "123", "town","street","1","example@email.com","123","","","","","","",null);
            verify(contactRepository).save(any(Contact.class));
            verify(addressRepository).save(any(Address.class));
            verify(userRepository).save(any(User.class));
            verify(companyRepository).save(any(Company.class));
        }
        catch (CompanyDoesNotMatchRegexException | IndustryDoesNotMatchRegexException |
                ZipCodeDoesNotMatchRegexException | TownDoesNotMatchRegexException |
                StreetDoesNotMatchRegexException | HouseNumberDoesNotMatchRegexException |
                EmailDoesNotMatchRegexException | PhoneNumberDoesNotMatchRegexException e) {
            fail();
        }
    }


}



