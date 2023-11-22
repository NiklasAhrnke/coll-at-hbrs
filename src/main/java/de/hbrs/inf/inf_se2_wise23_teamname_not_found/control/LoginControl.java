package de.hbrs.inf.inf_se2_wise23_teamname_not_found.control;

import com.vaadin.flow.component.UI;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.LoginState;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.Roles;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.DatabaseUserNotFound;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.PasswordDoesNotMatch;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.UserDeprecatedException;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.UserHasTwoProfilesException;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.User;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.CompanyRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.StudentRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.UserRepository;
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

    private UserRepository repository;
    private CompanyRepository companyRepository;
    private StudentRepository studentRepository;
    private PasswordEncoder passwordEncoder;

    public LoginState authenticate(String username, String password) throws DatabaseUserNotFound, PasswordDoesNotMatch, UserDeprecatedException, UserHasTwoProfilesException {
        if(!this.repository.existsByUsername(username)) {
            throw new DatabaseUserNotFound();
        }

        User user = this.getUserWithJPA(username);

        if(!this.passwordEncoder.matches(password, user.getPassword())) {
            throw new PasswordDoesNotMatch();
        }

        if(user.getDeprecated()) {
            throw new UserDeprecatedException();
        }

        boolean isStudent = this.studentRepository.existsByUserUserId(user.getUserId());
        boolean isCompany = this.companyRepository.existsByUserUserId(user.getUserId());

        //Check if has Profile | If not send to Profile creation View
        if(isCompany && isStudent) {
            //User has two Profiles WHAT???
            throw new UserHasTwoProfilesException();
        }

        UI.getCurrent().getSession().setAttribute(SessionKeyStrings.CURRENT_USER, user);
        System.out.println("HAAAAAAALLLLO " + isCompany + " s " + isStudent);
        if(isStudent || isCompany) {
            if(isStudent){
                this.grantRoles(username, password, Roles.STUDENT);
                UI.getCurrent().getSession().setAttribute(SessionKeyStrings.USER_ROLE, Roles.STUDENT);
                System.out.println("is student");
            } else {
                this.grantRoles(username, password, Roles.COMPANY);
                UI.getCurrent().getSession().setAttribute(SessionKeyStrings.USER_ROLE, Roles.COMPANY);
            }
            return LoginState.LOGIN_SUCCESS;
        }

        this.grantRoles(username, password, Roles.CREATE_PROFILE);

        return LoginState.PROFILE_CREATE;
    }

    private User getUserWithJPA(String username) throws DatabaseUserNotFound {
        User user = this.repository.findUserByUsername(username);
        if(user == null) throw new DatabaseUserNotFound();
        return user;
    }

    private void grantRoles(String username, String password, String role) {
        Authentication authentication = new UsernamePasswordAuthenticationToken(username, this.passwordEncoder.encode(password), Collections.singleton(new SimpleGrantedAuthority("ROLE_" + role)));
        SecurityContext securityContext = SecurityContextHolder.createEmptyContext();
        securityContext.setAuthentication(authentication);
        SecurityContextHolder.setContext(securityContext);
    }
}
