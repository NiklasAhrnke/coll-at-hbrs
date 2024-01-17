package de.hbrs.inf.inf_se2_wise23_teamname_not_found.control;

import com.vaadin.flow.component.UI;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.CompanyDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.StudentDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.*;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.factories.CompanyFactory;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.factories.StudentFactory;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.*;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.Roles;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.UserNotFoundException;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.PasswordDoesNotMatchException;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.UserDeprecatedException;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.SessionKeyStrings;

import lombok.AllArgsConstructor;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Collections;

@Component
@AllArgsConstructor
public class LoginControl {

    private final UserRepository userRepository;
    private final CompanyRepository companyRepository;
    private final StudentRepository studentRepository;
    private final ContactRepository contactRepository;
    private final AddressRepository addressRepository;
    private final CurriculumVitaeRepository curriculumVitaeRepository;
    private final PasswordEncoder passwordEncoder;

    public boolean authenticate(String username, String password) throws UserNotFoundException, PasswordDoesNotMatchException, UserDeprecatedException {
        if(!userRepository.existsByUsername(username)) {
            throw new UserNotFoundException();
        }

        User user = userRepository.findUserByUsername(username);

        if(!this.passwordEncoder.matches(password, user.getPassword())) {
            throw new PasswordDoesNotMatchException();
        }

        if(user.getDeprecated()) {
            throw new UserDeprecatedException();
        }

        Contact contact = contactRepository.findContactByContactId(user.getContact().getContactId());
        Address address = addressRepository.findAddressByAddressId(user.getAddress().getAddressId());
        if(this.studentRepository.existsByUserUserId(user.getUserId())) {
            Student student = studentRepository.findStudentByUser_UserId(user.getUserId());
            CurriculumVitae curriculumVitae = null;
            if(student.getCurriculumVitae() != null) {
                curriculumVitae = curriculumVitaeRepository.findCurriculumVitaeByCurriculumVitaeId(student.getCurriculumVitae().getCurriculumVitaeId());
            }
            StudentDTO studentDTO = StudentFactory.createStudentDTO(student, user, contact, address, curriculumVitae);
            UI.getCurrent().getSession().setAttribute(SessionKeyStrings.CURRENT_USER, studentDTO);
            UI.getCurrent().getSession().setAttribute(SessionKeyStrings.USER_ROLE, Roles.STUDENT);
            this.grantRoles(username, password, Roles.STUDENT);
        } else {
            Company company = companyRepository.findCompanyByUser(user);
            CompanyDTO companyDTO = CompanyFactory.createCompanyDTO(company, user, contact, address);
            UI.getCurrent().getSession().setAttribute(SessionKeyStrings.CURRENT_USER, companyDTO);
            UI.getCurrent().getSession().setAttribute(SessionKeyStrings.USER_ROLE, Roles.COMPANY);
            this.grantRoles(username, password, Roles.COMPANY);
        }

        return true;
    }

    private void grantRoles(String username, String password, String role) {
        Authentication authentication = new UsernamePasswordAuthenticationToken(username, this.passwordEncoder.encode(password), Collections.singleton(new SimpleGrantedAuthority("ROLE_" + role)));
        SecurityContext securityContext = SecurityContextHolder.createEmptyContext();
        securityContext.setAuthentication(authentication);
        SecurityContextHolder.setContext(securityContext);
    }
}
