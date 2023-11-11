package de.hbrs.inf.inf_se2_wise23_teamname_not_found.control;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.DatabaseUserNotFoundException;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.UserDeprecatedException;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.UserDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.User;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.factories.UserFactory;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.UserRepository;
import lombok.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
public class LoginControl {

    @Autowired
    private UserRepository repository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public boolean authenticate(@NonNull String username, @NonNull String password) throws DatabaseUserNotFoundException, UserDeprecatedException {
        return this.passwordEncoder.matches(password, this.getUserWithJPA(username).getPassword());
    }

    private User getUserWithJPA(String username) throws DatabaseUserNotFoundException, UserDeprecatedException {
        UserDTO userDTO = this.repository.findUserByUsername(username);
        User user = UserFactory.createUser(userDTO);
        if(user == null) throw new DatabaseUserNotFoundException();
        if(user.getDeprecated()) throw new UserDeprecatedException();
        return user;
    }
}
