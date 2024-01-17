package de.hbrs.inf.inf_se2_wise23_teamname_not_found.control;

import com.vaadin.flow.component.UI;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.*;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.CompanyDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.ProvisionalUserDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.StudentDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Company;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Student;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.factories.*;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.*;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.PatternMatching;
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

    public ProvisionalUserDTO registerProvisionalUser(String username, String password, String confirmPassword, String usernameRegexPattern, String passwordRegexPattern) throws UserAlreadyExistsException, UsernameDoesNotMatchRegexException, PasswordDoesNotMatchRegexException, PasswordDoesNotEqualConfirmException {
        Pattern usernamePattern = Pattern.compile(usernameRegexPattern);
        if(!usernamePattern.matcher(username).matches()) {
            throw new UsernameDoesNotMatchRegexException();
        }

        if(this.userRepository.existsByUsername(username)) {
            throw new UserAlreadyExistsException();
        }

        Pattern passwordPattern = Pattern.compile(passwordRegexPattern);
        if(!passwordPattern.matcher(password).matches()) {
            throw new PasswordDoesNotMatchRegexException();
        }

        if(!password.equals(confirmPassword)) {
            throw new PasswordDoesNotEqualConfirmException();
        }

        return new ProvisionalUserDTO(username, password);
    }

    public void registerCompany(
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
            ) throws CompanyDoesNotMatchRegexException, IndustryDoesNotMatchRegexException, TownDoesNotMatchRegexException, ZipCodeDoesNotMatchRegexException, StreetDoesNotMatchRegexException, HouseNumberDoesNotMatchRegexException, EmailDoesNotMatchRegexException, PhoneNumberDoesNotMatchRegexException {

        if(!PatternMatching.checkPattern("[a-zA-Z\\s]{1,256}", companyName)) throw new CompanyDoesNotMatchRegexException();
        if(!PatternMatching.checkPattern("[a-zA-Z\\s]{1,128}", industry)) throw new IndustryDoesNotMatchRegexException();
        checkRegexAddress(zipCode, town, street, houseNumber);
        checkRegexContact(email, telephone);

        CompanyDTO companyDTO = new CompanyDTO(
                UUID.randomUUID(),
                companyName,
                industry,
                socialMediaLinkedIn.isEmpty() ? null : socialMediaLinkedIn,
                socialMediaXing.isEmpty() ? null : socialMediaXing,
                socialMediaX.isEmpty() ? null : socialMediaX,
                socialMediaInstagram.isEmpty() ? null : socialMediaInstagram,
                socialMediaFacebook.isEmpty() ? null : socialMediaFacebook,
                socialMediaTikTok.isEmpty() ? null : socialMediaTikTok,
                -1.0,
                0,
                UUID.randomUUID(),
                provisionalUserDTO.getUsername(),
                passwordEncoder.encode(provisionalUserDTO.getPassword()),
                description.isEmpty() ? null : description,
                picture,
                false,
                UUID.randomUUID(),
                email,
                telephone.isEmpty() ? null : telephone,
                UUID.randomUUID(),
                street,
                houseNumber,
                zipCode,
                town);
        try {
            Company newCompany = companyRepository.save(CompanyFactory.createCompany(companyDTO));
            UI.getCurrent().getSession().setAttribute(SessionKeyStrings.CURRENT_USER, CompanyFactory.createCompanyDTO(newCompany, newCompany.getUser(), newCompany.getUser().getContact(), newCompany.getUser().getAddress()));
            this.grantRoles(companyDTO.getUsername(), companyDTO.getPassword(), Roles.COMPANY);
            UI.getCurrent().getSession().setAttribute(SessionKeyStrings.USER_ROLE, Roles.COMPANY);
        } catch (Exception e) {
            System.out.println("provisional exception printing");
        }
    }

    public void registerStudent(
            ProvisionalUserDTO provisionalUserDTO,
            String firstName,
            String lastName,
            String degreeProgram,
            LocalDate dateOfBirth,
            String registrationNumber,
            String description,
            byte[] picture,
            String email,
            String phone_number,
            String street,
            String houseNumber,
            String postalCode,
            String town,
            byte[] curriculumVitaeData
    ) throws FirstNameDoesNotMatchRegexException, LastNameDoesNotMatchRegexException, ZipCodeDoesNotMatchRegexException, RegistrationNumberDoesNotMatchRegexException, DegreeProgramDoesNotMatchRegexException, EmailDoesNotMatchRegexException, TownDoesNotMatchRegexException, PhoneNumberDoesNotMatchRegexException, StreetDoesNotMatchRegexException, HouseNumberDoesNotMatchRegexException, RegistrationNumberAlreadyUsedException, DateOfBirthIsNullException {

        if(!PatternMatching.checkPattern("[a-zA-Z\\s]{1,64}", firstName)) throw new FirstNameDoesNotMatchRegexException();
        if(!PatternMatching.checkPattern("[a-zA-Z\\s]{1,64}", lastName)) throw new LastNameDoesNotMatchRegexException();
        if(!PatternMatching.checkPattern("[a-zA-Z\\s]{1,256}", degreeProgram)) throw new DegreeProgramDoesNotMatchRegexException();
        if(dateOfBirth == null || dateOfBirth.isAfter(LocalDate.now())) {
            throw new DateOfBirthIsNullException();
        }
        if(!PatternMatching.checkPattern("\\d{7}", registrationNumber)) throw new RegistrationNumberDoesNotMatchRegexException();
        checkRegexAddress(postalCode, town, street, houseNumber);
        checkRegexContact(email, phone_number);

        if(studentRepository.existsStudentByRegistrationNumber(Integer.parseInt(registrationNumber))) {
            throw new RegistrationNumberAlreadyUsedException();
        }

        String hash = null;
        if(curriculumVitaeData != null) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                byte[] byteHash = messageDigest.digest(curriculumVitaeData);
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
                Integer.parseInt(registrationNumber),
                UUID.randomUUID(),
                provisionalUserDTO.getUsername(),
                passwordEncoder.encode(provisionalUserDTO.getPassword()),
                description.isEmpty() ? null : description,
                picture,
                false,
                UUID.randomUUID(),
                email,
                phone_number.isEmpty() ? null : phone_number,
                UUID.randomUUID(),
                street,
                houseNumber,
                postalCode,
                town,
                curriculumVitaeData == null ? null : UUID.randomUUID(),
                hash,
                curriculumVitaeData
        );
        try {
            Student newStudent = studentRepository.save(StudentFactory.createStudent(studentDTO));
            UI.getCurrent().getSession().setAttribute(SessionKeyStrings.CURRENT_USER, StudentFactory.createStudentDTO(newStudent, newStudent.getUser(), newStudent.getUser().getContact(), newStudent.getUser().getAddress(), newStudent.getCurriculumVitae() == null ? null : newStudent.getCurriculumVitae()));
            this.grantRoles(studentDTO.getUsername(), studentDTO.getPassword(), Roles.STUDENT);
            UI.getCurrent().getSession().setAttribute(SessionKeyStrings.USER_ROLE, Roles.STUDENT);
        } catch (Exception e) {
            System.out.println("provisional exception printing");
        }
    }

    private void grantRoles(String username, String password, String role) {
        Authentication authentication = new UsernamePasswordAuthenticationToken(username, this.passwordEncoder.encode(password), Collections.singleton(new SimpleGrantedAuthority("ROLE_" + role)));
        SecurityContext securityContext = SecurityContextHolder.createEmptyContext();
        securityContext.setAuthentication(authentication);
        SecurityContextHolder.setContext(securityContext);
    }

    private void checkRegexAddress(String postalCode, String town, String street, String houseNumber) throws ZipCodeDoesNotMatchRegexException, TownDoesNotMatchRegexException, StreetDoesNotMatchRegexException, HouseNumberDoesNotMatchRegexException {
        if(!PatternMatching.checkPattern("\\d{1,8}", postalCode)) throw new ZipCodeDoesNotMatchRegexException();
        if(!PatternMatching.checkPattern("[a-zA-Z\\s]{1,64}", town)) throw new TownDoesNotMatchRegexException();
        if(!PatternMatching.checkPattern("[a-zA-Z\\s]{1,256}", street)) throw new StreetDoesNotMatchRegexException();
        if(!PatternMatching.checkPattern("\\d{1,7}[a-zA-Z]?", houseNumber)) throw new HouseNumberDoesNotMatchRegexException();
    }

    private void checkRegexContact(String email, String telephone) throws EmailDoesNotMatchRegexException, PhoneNumberDoesNotMatchRegexException {
        if(!PatternMatching.checkPattern("^\\S{1,140}@\\S{1,102}\\.\\S{1,14}$", email)) throw new EmailDoesNotMatchRegexException();
        if(!PatternMatching.checkPattern("\\d{0,64}", telephone)) throw new PhoneNumberDoesNotMatchRegexException();
    }
}
