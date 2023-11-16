package de.hbrs.inf.inf_se2_wise23_teamname_not_found.control;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.UserDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.factories.UserFactory;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.RegistrationError;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Address;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Contact;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.User;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.UserRepository;

import lombok.AllArgsConstructor;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.regex.Pattern;

@Component
@AllArgsConstructor
public class RegistrationControl {

    private UserRepository userRepository;
    private PasswordEncoder passwordEncoder;

    public Set<RegistrationError> registerUser(String username, String password, String confirmPassword, String regexPattern) {
        Set<RegistrationError> errors = new HashSet<>();

        if(this.userRepository.existsByUsername(username)) {
            errors.add(RegistrationError.NAME_ALREADY_EXISTS);
        }

        Pattern pattern = Pattern.compile(regexPattern);
        /*if(!pattern.matcher(password).matches()) {
            errors.add(RegistrationError.PASSWORD_DOES_NOT_MATCH_REGEX);
        }*/

        if(!password.equals(confirmPassword)) {
            errors.add(RegistrationError.PASSWORD_DOES_NOT_MATCH);
        }

        if(!errors.isEmpty()) {
            return EnumSet.copyOf(errors);
        }

        Address address = new Address(null, "", "","","");
        Contact contact = new Contact(null, username, "");
        User user = new User(null, username, this.passwordEncoder.encode(password), "", null, false, contact, address);

        this.userRepository.save(user);

        return EnumSet.noneOf(RegistrationError.class);
    }
}
