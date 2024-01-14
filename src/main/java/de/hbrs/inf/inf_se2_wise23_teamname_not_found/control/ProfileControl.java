package de.hbrs.inf.inf_se2_wise23_teamname_not_found.control;

import com.vaadin.flow.component.UI;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.*;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.CompanyDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.StudentDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.*;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.factories.*;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.*;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.SessionKeyStrings;
import lombok.AllArgsConstructor;

import org.bouncycastle.util.encoders.Hex;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDate;
import java.util.UUID;
import java.util.regex.Pattern;

@Component
@AllArgsConstructor
public class ProfileControl {

    private final UserRepository userRepository;
    private final StudentRepository studentRepository;
    private final CompanyRepository companyRepository;
    private final ContactRepository contactRepository;
    private final AddressRepository addressRepository;

    // TODO: Deprecated (Needs to be deleted)
    public void updateProfile(StudentDTO studentDTO) {
        Student student = StudentFactory.createStudent(studentDTO);
        Contact contact = ContactFactory.createContact(studentDTO);
        studentRepository.save(student);
        contactRepository.save(contact);

    }

    // TODO: Deprecated (Needs to be deleted)
    public void updateProfile(CompanyDTO companyDTO){
        Company company = CompanyFactory.createCompany(companyDTO);
        companyRepository.save(company);
    }

    public void deprecateUser() throws UserDeprecatedException {
        String userName = SecurityContextHolder.getContext().getAuthentication().getName();
        User currentUser = userRepository.findUserByUsername(userName);
        System.out.println(currentUser.getUserId() + currentUser.getUsername());
        // check if user is already deprecated
        if(currentUser.getDeprecated()){
            throw new UserDeprecatedException();
        }
        // change users status to inactive
        currentUser.setDeprecated(true);
        userRepository.save(currentUser);
    }

    public void editCompany(
            CompanyDTO companyDTO,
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
        Pattern pattern = Pattern.compile("[a-zA-Z\\s]{1,256}");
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
        }

        companyDTO.setName(companyName);
        companyDTO.setIndustry(industry);
        companyDTO.setDescription(description.equals("") ? null : description);
        companyDTO.setPostalCode(zipCode);
        companyDTO.setTown(town);
        companyDTO.setStreet(street);
        companyDTO.setHouseNumber(houseNumber);
        companyDTO.setEmail(email);
        companyDTO.setPhone_number(telephone.equals("") ? null : telephone);
        companyDTO.setSocialMediaLinkedIn(socialMediaLinkedIn.equals("") ? null : socialMediaLinkedIn);
        companyDTO.setSocialMediaXing(socialMediaXing.equals("") ? null : socialMediaXing);
        companyDTO.setSocialMediaX(socialMediaX.equals("") ? null : socialMediaX);
        companyDTO.setSocialMediaInstagram(socialMediaInstagram.equals("") ? null : socialMediaInstagram);
        companyDTO.setSocialMediaFacebook(socialMediaFacebook.equals("") ? null : socialMediaFacebook);
        companyDTO.setSocialMediaTikTok(socialMediaTikTok.equals("") ? null : socialMediaTikTok);
        if(picture != null) {
            companyDTO.setPicture(picture);
        }

        try {
            companyRepository.save(CompanyFactory.createCompany(companyDTO));
            UI.getCurrent().getSession().setAttribute(SessionKeyStrings.CURRENT_USER, companyDTO);
        } catch (Exception e) {
            System.out.println("provisional exception printing");
        }
    }

    public void editStudent(
            StudentDTO studentDTO,
            String firstName,
            String lastName,
            String degreeProgram,
            LocalDate dateOfBirth,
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
        if (!pattern.matcher(firstName).matches()) {
            throw new FirstNameDoesNotMatchRegexException();
        }
        pattern = Pattern.compile("[a-zA-Z\\s]{1,64}");
        if (!pattern.matcher(lastName).matches()) {
            throw new LastNameDoesNotMatchRegexException();
        }
        pattern = Pattern.compile("[a-zA-Z\\s]{1,256}");
        if (!pattern.matcher(degreeProgram).matches()) {
            throw new DegreeProgramDoesNotMatchRegexException();
        }
        if (dateOfBirth == null || dateOfBirth.isAfter(LocalDate.now())) {
            throw new DateOfBirthIsNullException();
        }
        pattern = Pattern.compile("\\d{1,8}");
        if (!pattern.matcher(postalCode).matches()) {
            throw new ZipCodeDoesNotMatchRegexException();
        }
        pattern = Pattern.compile("[a-zA-Z\\s]{1,64}");
        if (!pattern.matcher(town).matches()) {
            throw new TownDoesNotMatchRegexException();
        }
        pattern = Pattern.compile("[a-zA-Z\\s]{1,256}");
        if (!pattern.matcher(street).matches()) {
            throw new StreetDoesNotMatchRegexException();
        }
        pattern = Pattern.compile("\\d{1,7}[a-zA-Z]?");
        if (!pattern.matcher(houseNumber).matches()) {
            throw new HouseNumberDoesNotMatchRegexException();
        }
        pattern = Pattern.compile("^\\S{1,140}@\\S{1,102}\\.\\S{1,14}$");
        if (!pattern.matcher(email).matches()) {
            throw new EmailDoesNotMatchRegexException();
        }
        pattern = Pattern.compile("\\d{0,64}");
        if (!pattern.matcher(phone_number).matches()) {
            throw new PhoneNumberDoesNotMatchRegexException();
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

        studentDTO.setFirstName(firstName);
        studentDTO.setLastName(lastName);
        studentDTO.setDegreeProgram(degreeProgram);
        studentDTO.setDateOfBirth(dateOfBirth);
        studentDTO.setDescription(description.equals("") ? null : description);
        if(picture != null) {
            studentDTO.setPicture(picture);
        }
        studentDTO.setEmail(email);
        studentDTO.setPhone_number(phone_number.equals("") ? null : phone_number);
        studentDTO.setStreet(street);
        studentDTO.setPostalCode(postalCode);
        studentDTO.setHouseNumber(houseNumber);
        studentDTO.setTown(town);
        if(curriculumVitaeData != null) {
            studentDTO.setCurriculumVitaeId(studentDTO.getCurriculumVitaeId() != null ? studentDTO.getCurriculumVitaeId() : UUID.randomUUID());
            studentDTO.setCurriculumVitaeData(curriculumVitaeData);
            studentDTO.setHash(hash);
        }

        try {
            Student updatedStudent = studentRepository.save(StudentFactory.createStudent(studentDTO));
            if(curriculumVitaeData != null) {
                studentDTO.setCurriculumVitaeId(updatedStudent.getCurriculumVitae().getCurriculumVitaeId());
            }
            UI.getCurrent().getSession().setAttribute(SessionKeyStrings.CURRENT_USER, studentDTO);
        } catch (Exception e) {
            System.out.println("provisional exception printing");
        }
    }
}
