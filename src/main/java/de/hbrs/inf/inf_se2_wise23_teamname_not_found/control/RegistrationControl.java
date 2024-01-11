package de.hbrs.inf.inf_se2_wise23_teamname_not_found.control;

import com.vaadin.flow.component.UI;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.*;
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

    public ProvisionalUserDTO registerProvisionalUser(String username, String password, String confirmPassword, String usernameRegexPattern, String passwordRegexPattern) throws UserAlreadyExistsException, UsernameDoesNotMatchRegexException, PasswordDoesNotMatchRegexException, PasswordDoesNotEqualConfirmException {
        Pattern usernamePattern = Pattern.compile(usernameRegexPattern);
        if(!usernamePattern.matcher(username).matches()) {
            throw new UsernameDoesNotMatchRegexException();
        }

        /*if(this.userRepository.existsByUsername(username)) {
            throw new UserAlreadyExistsException();
        }

        Pattern passwordPattern = Pattern.compile(passwordRegexPattern);
        if(!passwordPattern.matcher(password).matches()) {
            throw new PasswordDoesNotMatchRegexException();
        }

        if(!password.equals(confirmPassword)) {
            throw new PasswordDoesNotEqualConfirmException();
        }*/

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
        /*Pattern pattern = Pattern.compile("[a-zA-Z\\s]{1,256}");
        if(!pattern.matcher(companyName).matches()) {
            throw new CompanyDoesNotMatchRegexException();
        }
        pattern = Pattern.compile("[a-zA-Z\\s]{1,128}");
        if(!pattern.matcher(industry).matches()) {
            throw new IndustryDoesNotMatchRegexException();
        }
        pattern = Pattern.compile("\\d{1,8}");
        if(!pattern.matcher(zipCode).matches()) {
            throw new ZipCodeDoesNotMatchRegexException();
        }
        pattern = Pattern.compile("[a-zA-Z\\s]{1,64}");
        if(!pattern.matcher(town).matches()) {
            throw new TownDoesNotMatchRegexException();
        }
        pattern = Pattern.compile("[a-zA-Z\\s]{1,256}");
        if(!pattern.matcher(street).matches()) {
            throw new StreetDoesNotMatchRegexException();
        }
        pattern = Pattern.compile("\\d{1,7}[a-zA-Z]?");
        if(!pattern.matcher(houseNumber).matches()) {
            throw new HouseNumberDoesNotMatchRegexException();
        }
        pattern = Pattern.compile("^\\S{1,140}@\\S{1,102}\\.\\S{1,14}$");
        if(!pattern.matcher(email).matches()) {
            throw new EmailDoesNotMatchRegexException();
        }
        pattern = Pattern.compile("\\d{0,64}");
        if(!pattern.matcher(telephone).matches()) {
            throw new PhoneNumberDoesNotMatchRegexException();
        }*/

        CompanyDTO companyDTO = new CompanyDTO(
                UUID.randomUUID(),
                companyName,
                industry,
                socialMediaLinkedIn.equals("") ? null : socialMediaLinkedIn,
                socialMediaXing.equals("") ? null : socialMediaXing,
                socialMediaX.equals("") ? null : socialMediaX,
                socialMediaInstagram.equals("") ? null : socialMediaInstagram,
                socialMediaFacebook.equals("") ? null : socialMediaFacebook,
                socialMediaTikTok.equals("") ? null : socialMediaTikTok,
                -1.0,
                0,
                UUID.randomUUID(),
                provisionalUserDTO.getUsername(),
                passwordEncoder.encode(provisionalUserDTO.getPassword()),
                description.equals("") ? null : description,
                picture,
                false,
                UUID.randomUUID(),
                email,
                telephone.equals("") ? null : telephone,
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
        Pattern pattern = Pattern.compile("[a-zA-Z\\s]{1,64}");
        if(!pattern.matcher(firstName).matches()) {
            throw new FirstNameDoesNotMatchRegexException();
        }
        pattern = Pattern.compile("[a-zA-Z\\s]{1,64}");
        if(!pattern.matcher(lastName).matches()) {
            throw new LastNameDoesNotMatchRegexException();
        }
        pattern = Pattern.compile("[a-zA-Z\\s]{1,256}");
        if(!pattern.matcher(degreeProgram).matches()) {
            throw new DegreeProgramDoesNotMatchRegexException();
        }
        if(dateOfBirth == null || dateOfBirth.isAfter(LocalDate.now())) {
            throw new DateOfBirthIsNullException();
        }
        pattern = Pattern.compile("\\d{7}");
        if(!pattern.matcher(registrationNumber).matches()) {
            throw new RegistrationNumberDoesNotMatchRegexException();
        }
        pattern = Pattern.compile("\\d{1,8}");
        if(!pattern.matcher(postalCode).matches()) {
            throw new ZipCodeDoesNotMatchRegexException();
        }
        pattern = Pattern.compile("[a-zA-Z\\s]{1,64}");
        if(!pattern.matcher(town).matches()) {
            throw new TownDoesNotMatchRegexException();
        }
        pattern = Pattern.compile("[a-zA-Z\\s]{1,256}");
        if(!pattern.matcher(street).matches()) {
            throw new StreetDoesNotMatchRegexException();
        }
        pattern = Pattern.compile("\\d{1,7}[a-zA-Z]?");
        if(!pattern.matcher(houseNumber).matches()) {
            throw new HouseNumberDoesNotMatchRegexException();
        }
        pattern = Pattern.compile("^\\S{1,140}@\\S{1,102}\\.\\S{1,14}$");
        if(!pattern.matcher(email).matches()) {
            throw new EmailDoesNotMatchRegexException();
        }
        pattern = Pattern.compile("\\d{0,64}");
        if(!pattern.matcher(phone_number).matches()) {
            throw new PhoneNumberDoesNotMatchRegexException();
        }
        if(studentRepository.existsStudentByRegistrationNumber(Integer.parseInt(registrationNumber))) {
            throw new RegistrationNumberAlreadyUsedException();
        }

        String hash = null;
        if(curriculumVitaeData != null) {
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
                Integer.parseInt(registrationNumber),
                UUID.randomUUID(),
                provisionalUserDTO.getUsername(),
                passwordEncoder.encode(provisionalUserDTO.getPassword()),
                description.equals("") ? null : description,
                picture,
                false,
                UUID.randomUUID(),
                email,
                phone_number.equals("") ? null : phone_number,
                UUID.randomUUID(),
                street,
                houseNumber,
                postalCode,
                town,
                UUID.randomUUID(),
                hash,
                curriculumVitaeData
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
        }
    }

    private void grantRoles(String username, String password, String role) {
        Authentication authentication = new UsernamePasswordAuthenticationToken(username, this.passwordEncoder.encode(password), Collections.singleton(new SimpleGrantedAuthority("ROLE_" + role)));
        SecurityContext securityContext = SecurityContextHolder.createEmptyContext();
        securityContext.setAuthentication(authentication);
        SecurityContextHolder.setContext(securityContext);
    }
}
