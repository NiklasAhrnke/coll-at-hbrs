package de.hbrs.inf.inf_se2_wise23_teamname_not_found.control;

import com.vaadin.flow.component.UI;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.DatabaseUserNotFound;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.PasswordDoesNotMatch;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.UserDeprecatedException;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.User;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.Collections;

@Component
public class LoginControl {

    @Autowired
    private UserRepository repository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public void authenticate(String username, String password) throws DatabaseUserNotFound, PasswordDoesNotMatch, UserDeprecatedException {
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

        Authentication authentication = new UsernamePasswordAuthenticationToken(user, this.passwordEncoder.encode(password), Collections.singleton(new SimpleGrantedAuthority("ROLE_USER")));
        SecurityContext securityContext = SecurityContextHolder.createEmptyContext();
        securityContext.setAuthentication(authentication);
        SecurityContextHolder.setContext(securityContext);

        UI.getCurrent().getSession().setAttribute("current_user", user);
    }

    private User getUserWithJPA(String username) throws DatabaseUserNotFound {
        User user = this.repository.findUserByUsername(username);
        if(user == null) throw new DatabaseUserNotFound();
        return user;
    }
}
