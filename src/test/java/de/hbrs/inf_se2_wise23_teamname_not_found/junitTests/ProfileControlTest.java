package de.hbrs.inf_se2_wise23_teamname_not_found.junitTests;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.ProfileControl;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.*;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.CompanyDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.StudentDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.User;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.CompanyRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.ContactRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.StudentRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.TestingAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.context.SecurityContextImpl;

import java.time.LocalDate;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.MockitoAnnotations.openMocks;

@ExtendWith(MockitoExtension.class)
public class ProfileControlTest {

    @Spy
    private UserRepository userRepository;
    @Spy
    private StudentRepository studentRepository;
    @Spy
    private CompanyRepository companyRepository;
    @Spy
    private ContactRepository contactRepository;
    private SecurityContextImpl securityContext;
    @InjectMocks
    private ProfileControl profileControl;

    private User testUser;

    private StudentDTO studentDTO;

    private CompanyDTO companyDTO;

    @BeforeEach
    public void setup() {
        securityContext = new SecurityContextImpl();
        testUser = new User(new UUID(12, 12), "user", "password", "description", null, false, null, null);
        studentDTO = new StudentDTO();
        companyDTO = new CompanyDTO();
        openMocks(this);
    }

    @DisplayName("Profile Control throws deprecateException if user is deprecated and does not save it")
    @Test
    public void deprecateExceptionTest() {
        try(MockedStatic<SecurityContextHolder> securityContextHolderMockedStatic = Mockito.mockStatic(SecurityContextHolder.class)){
            TestingAuthenticationToken authentication = new TestingAuthenticationToken("user", "password");
            securityContext.setAuthentication(authentication);
            securityContextHolderMockedStatic.when(SecurityContextHolder::getContext).thenReturn(securityContext);
            testUser.setDeprecated(true);
            Mockito.when(userRepository.findUserByUsername("user")).thenReturn(testUser);
            assertThrows(UserDeprecatedException.class, () -> {
                profileControl.deprecateUser();
            });
            verify(userRepository, Mockito.times(0)).save(ArgumentMatchers.any(User.class));
        }
    }

    @DisplayName("Profile Control deprecateUser sets user deprecated and saves it")
    @Test
    public void deprecateTest() {
        try (MockedStatic<SecurityContextHolder> securityContextHolderMockedStatic= Mockito.mockStatic(SecurityContextHolder.class)) {
            TestingAuthenticationToken authentication = new TestingAuthenticationToken("user", "password");
            securityContext.setAuthentication(authentication);
            securityContextHolderMockedStatic.when(SecurityContextHolder::getContext).thenReturn(securityContext);
            Mockito.when(userRepository.findUserByUsername("user")).thenReturn(testUser);
            profileControl.deprecateUser();
            assertEquals(true, testUser.getDeprecated());
            verify(userRepository, Mockito.times(1)).save(ArgumentMatchers.any(User.class));

        } catch (UserDeprecatedException e) {
            fail();
        }
    }

    @DisplayName("Profile Control updateProfile saves student and contact")
    @Test
    public void updateStudentProfileTest() {

        assertThrows(FirstNameDoesNotMatchRegexException.class, () -> profileControl.editStudent(studentDTO, "wrongregex1", "test", "test", LocalDate.now().minusDays(1), "test", null, "test@test.test","123456789" , "test", "1", "11111", "test", null));
        assertThrows(LastNameDoesNotMatchRegexException.class, () -> profileControl.editStudent(studentDTO, "test", "wrongregex1", "test", LocalDate.now().minusDays(1), "test", null, "test@test.test","123456789" , "test", "1", "11111", "test", null));
        assertThrows(DegreeProgramDoesNotMatchRegexException.class, () -> profileControl.editStudent(studentDTO, "test", "test", "wrongregex1", LocalDate.now().minusDays(1), "test", null, "test@test.test","123456789" , "test", "1", "11111", "test", null));
        assertThrows(DateOfBirthIsNullException.class, () -> profileControl.editStudent(studentDTO, "test", "test", "test", null, "test", null, "test@test.test","123456789" , "test", "1", "11111", "test", null));
        assertThrows(ZipCodeDoesNotMatchRegexException.class, () -> profileControl.editStudent(studentDTO, "test", "test", "test", LocalDate.now().minusDays(1), "test", null, "test@test.test","123456789" , "test", "1", "wrongregex1", "test", null));
        assertThrows(TownDoesNotMatchRegexException.class, () -> profileControl.editStudent(studentDTO, "test", "test", "test", LocalDate.now().minusDays(1), "test", null, "test@test.test","123456789" , "test", "1", "11111", "wrongregex1", null));
        assertThrows(StreetDoesNotMatchRegexException.class, () -> profileControl.editStudent(studentDTO, "test", "test", "test", LocalDate.now().minusDays(1), "test", null, "test@test.test","123456789" , "wrongregex1", "1", "11111", "test", null));
        assertThrows(HouseNumberDoesNotMatchRegexException.class, () -> profileControl.editStudent(studentDTO, "test", "test", "test", LocalDate.now().minusDays(1), "test", null, "test@test.test","123456789" , "test", "wrongregex1", "11111", "test", null));
        assertThrows(EmailDoesNotMatchRegexException.class, () -> profileControl.editStudent(studentDTO, "test", "test", "test", LocalDate.now().minusDays(1), "test", null, "wrongregex1","123456789" , "test", "1", "11111", "test", null));
        assertThrows(PhoneNumberDoesNotMatchRegexException.class, () -> profileControl.editStudent(studentDTO, "test", "test", "test", LocalDate.now().minusDays(1), "test", null, "test@test.test","wrongregex1" , "test", "1", "11111", "test", null));

    }

    @DisplayName("Profile Control updateProfile throws the correct Exceptions")
    @Test
    public void updateCompanyProfileRegexTest() {
        assertThrows(CompanyDoesNotMatchRegexException.class, () -> profileControl.editCompany(companyDTO, "wrongregex1", "test", "test", "11111", "test", "test", "1", "test@test.test", "01234567890", "", "", "", "", "", "", null));
        assertThrows(IndustryDoesNotMatchRegexException.class, () -> profileControl.editCompany(companyDTO, "test", "wrongregex1", "test", "11111", "test", "test", "1", "test@test.test", "01234567890", "", "", "", "", "", "", null));
        assertThrows(ZipCodeDoesNotMatchRegexException.class, () -> profileControl.editCompany(companyDTO, "test", "test", "test", "wrongregex1", "test", "test", "1", "test@test.test", "01234567890", "", "", "", "", "", "", null));
        assertThrows(TownDoesNotMatchRegexException.class, () -> profileControl.editCompany(companyDTO, "test", "test", "test", "11111", "wrongregex1", "test", "1", "test@test.test", "01234567890", "", "", "", "", "", "", null));
        assertThrows(StreetDoesNotMatchRegexException.class, () -> profileControl.editCompany(companyDTO, "test", "test", "test", "11111", "test", "wrongregex1", "1", "test@test.test", "01234567890", "", "", "", "", "", "", null));
        assertThrows(HouseNumberDoesNotMatchRegexException.class, () -> profileControl.editCompany(companyDTO, "test", "test", "test", "11111", "test", "test", "wrongregex1", "test@test.test", "01234567890", "", "", "", "", "", "", null));
        assertThrows(EmailDoesNotMatchRegexException.class, () -> profileControl.editCompany(companyDTO, "test", "test", "test", "11111", "test", "test", "1", "wrongregex1", "01234567890", "", "", "", "", "", "", null));
        assertThrows(PhoneNumberDoesNotMatchRegexException.class, () -> profileControl.editCompany(companyDTO, "test", "test", "test", "11111", "test", "test", "1", "test@test.test", "wrongregex1", "", "", "", "", "", "", null));

    }
}
