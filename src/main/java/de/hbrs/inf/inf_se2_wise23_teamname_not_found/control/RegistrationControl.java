package de.hbrs.inf.inf_se2_wise23_teamname_not_found.control;

import com.vaadin.flow.component.UI;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.PasswordDoesNotEqualConfirmException;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.PasswordDoesNotMatchRegexException;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.UserAlreadyExistsException;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.CompanyDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.ProvisionalUserDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.StudentDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.factories.*;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.*;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.Roles;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.SessionKeyStrings;
import lombok.AllArgsConstructor;

import org.bouncycastle.util.encoders.Hex;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDate;
import java.util.Collections;
import java.util.UUID;
import java.util.regex.Pattern;

@Component
@AllArgsConstructor
public class RegistrationControl {

    private final UserRepository userRepository;
    private final CompanyRepository companyRepository;
    private final StudentRepository studentRepository;
    private final ContactRepository contactRepository;
    private final AddressRepository addressRepository;
    private final CurriculumVitaeRepository curriculumVitaeRepository;
    private final PasswordEncoder passwordEncoder;

    public ProvisionalUserDTO registerProvisionalUser(String username, String password, String confirmPassword, String regexPattern) throws UserAlreadyExistsException, PasswordDoesNotMatchRegexException, PasswordDoesNotEqualConfirmException {
        if(this.userRepository.existsByUsername(username)) {
            throw new UserAlreadyExistsException();
        }

        Pattern passwordPattern = Pattern.compile(regexPattern);
/*        if(!passwordPattern.matcher(password).matches()) {
            throw new PasswordDoesNotMatchRegexException();
        }*/

        if(!password.equals(confirmPassword)) {
            throw new PasswordDoesNotEqualConfirmException();
        }

        return new ProvisionalUserDTO(username, password);
    }

    public CompanyDTO registerCompany(
            ProvisionalUserDTO provisionalUserDTO,
            String companyName,
            String industry,
            String description,
            String zipCode,
            String town,
            String street,
            String houseNumber,
            String email,
            String telephone,
            String socialMediaLinkedIn,
            String socialMediaXing,
            String socialMediaX,
            String socialMediaInstagram,
            String socialMediaFacebook,
            String socialMediaTikTok,
            byte[] picture
            ) {
        CompanyDTO companyDTO = new CompanyDTO(
                UUID.randomUUID(),
                companyName,
                industry,
                socialMediaLinkedIn,
                socialMediaXing,
                socialMediaX,
                socialMediaInstagram,
                socialMediaFacebook,
                socialMediaTikTok,
                -1.0,
                0,
                UUID.randomUUID(),
                provisionalUserDTO.getUsername(),
                passwordEncoder.encode(provisionalUserDTO.getPassword()),
                description,
                picture,
                false,
                UUID.randomUUID(),
                email,
                telephone,
                UUID.randomUUID(),
                street,
                houseNumber,
                zipCode,
                town);
        try {
            contactRepository.save(ContactFactory.createContact(companyDTO));
            addressRepository.save(AddressFactory.createAddress(companyDTO));
            userRepository.save(UserFactory.createUser(companyDTO));
            companyRepository.save(CompanyFactory.createCompany(companyDTO));
            UI.getCurrent().getSession().setAttribute(SessionKeyStrings.CURRENT_USER, companyDTO);
            this.grantRoles(companyDTO.getUsername(), companyDTO.getPassword(), Roles.COMPANY);
            UI.getCurrent().getSession().setAttribute(SessionKeyStrings.USER_ROLE, Roles.COMPANY);
        } catch (Exception e) {
            System.out.println("provisional exception printing");
        }
        return companyDTO;
    }

    public StudentDTO registerStudent(
            ProvisionalUserDTO provisionalUserDTO,
            String firstName,
            String lastName,
            String degreeProgram,
            LocalDate dateOfBirth,
            Integer registrationNumber,
            String description,
            byte[] picture,
            Boolean deprecated,
            String email,
            String phone_number,
            String street,
            String houseNumber,
            String postalCode,
            String town,
            String hash,
            byte[] curriculumVitaeData
    ) {
        if(picture != null) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                byte[] byteHash = messageDigest.digest(picture);
                hash = new String(Hex.encode(byteHash));

            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException(e);
            }
        }

        StudentDTO studentDTO = new StudentDTO(
                UUID.randomUUID(),
                firstName,
                lastName,
                degreeProgram,
                dateOfBirth,
                registrationNumber,
                UUID.randomUUID(),
                provisionalUserDTO.getUsername(),
                passwordEncoder.encode(provisionalUserDTO.getPassword()),
                description,
                picture,
                deprecated,
                UUID.randomUUID(),
                email,
                phone_number,
                UUID.randomUUID(),
                street,
                houseNumber,
                postalCode,
                town,
                UUID.randomUUID(),
                "",
                null
        );
        try {
            contactRepository.save(ContactFactory.createContact(studentDTO));
            addressRepository.save(AddressFactory.createAddress(studentDTO));
            curriculumVitaeRepository.save(CurriculumVitaeFactory.createCurriculumVitae(studentDTO));
            userRepository.save(UserFactory.createUser(studentDTO));
            studentRepository.save(StudentFactory.createStudent(studentDTO));
            UI.getCurrent().getSession().setAttribute(SessionKeyStrings.CURRENT_USER, studentDTO);
            this.grantRoles(studentDTO.getUsername(), studentDTO.getPassword(), Roles.STUDENT);
            UI.getCurrent().getSession().setAttribute(SessionKeyStrings.USER_ROLE, Roles.STUDENT);
        } catch (Exception e) {
            System.out.println("provisional exception printing");
            System.out.println(e.toString());
            System.out.println(e.getMessage());
        }
        return studentDTO;
    }

    private void grantRoles(String username, String password, String role) {
        Authentication authentication = new UsernamePasswordAuthenticationToken(username, this.passwordEncoder.encode(password), Collections.singleton(new SimpleGrantedAuthority("ROLE_" + role)));
        SecurityContext securityContext = SecurityContextHolder.createEmptyContext();
        securityContext.setAuthentication(authentication);
        SecurityContextHolder.setContext(securityContext);
    }
}
