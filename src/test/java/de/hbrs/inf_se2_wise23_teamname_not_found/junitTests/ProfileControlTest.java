package de.hbrs.inf_se2_wise23_teamname_not_found.junitTests;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.ProfileControl;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.UserDeprecatedException;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.CompanyDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.StudentDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.*;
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
            //profileControl.updateProfile(studentDTO);
            verify(studentRepository, Mockito.times(1)).save(ArgumentMatchers.any(Student.class));
            verify(contactRepository, Mockito.times(1)).save(ArgumentMatchers.any(Contact.class));
    }

    @DisplayName("Profile Control updateProfile saves company")
    @Test
    public void updateCompanyProfileTest() {
            //profileControl.updateProfile(companyDTO);
            verify(companyRepository, Mockito.times(1)).save(ArgumentMatchers.any(Company.class));
    }
}
