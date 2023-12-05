package de.hbrs.inf.inf_se2_wise23_teamname_not_found.control;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.ProfileAlreadyExistsException;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.UserDeprecatedException;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.CompanyDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.StudentDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.*;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.factories.CompanyFactory;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.factories.ContactFactory;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.factories.StudentFactory;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.CompanyRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.ContactRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.StudentRepository;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.UserRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.ProfileCreationError;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.Roles;

import lombok.AllArgsConstructor;

import org.bouncycastle.util.encoders.Hex;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.*;
import java.util.regex.Pattern;

@Component
@AllArgsConstructor
public class ProfileControl {

    private final UserRepository userRepository;
    private final StudentRepository studentRepository;
    private final CompanyRepository companyRepository;
    private final ContactRepository contactRepository;

    public Set<ProfileCreationError> createStudentProfile(User user, String firstname, String lastname, String DegreeOrgramm, LocalDate DateOfBirth, String matricalnumber, byte[] picture, byte[] cV) throws ProfileAlreadyExistsException {
        Set<ProfileCreationError> errors = new HashSet<>();
        this.checkUser(user);

        Pattern pattern = Pattern.compile("^[a-zA-Z]+$");
        if(!pattern.matcher(firstname).matches()) {
            errors.add(ProfileCreationError.FIRSTNAME_NOT_REGEX);
        }

        if(!pattern.matcher(lastname).matches()) {
            errors.add(ProfileCreationError.LASTNAME_NOT_REGEX);
        }

        if(DateOfBirth == null) {
            errors.add(ProfileCreationError.DATE_IS_NULL);
        }

        Pattern patternMatricalNumber = Pattern.compile("^[0-9]{7}$");
        if(!patternMatricalNumber.matcher(matricalnumber).matches()) {
            errors.add(ProfileCreationError.MATRICELNUMBER_NOT_REGEX);
        }

        String hash = "";

        if(picture != null) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                byte[] byteHash = messageDigest.digest(picture);
                hash = new String(Hex.encode(byteHash));

            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException(e);
            }
        }

        if(!errors.isEmpty()) {
            return EnumSet.copyOf(errors);
        }

        LocalDate dateOfBirth = LocalDate.ofInstant(DateOfBirth.atStartOfDay(ZoneId.systemDefault()).toInstant(),ZoneId.systemDefault());

        CurriculumVitae curriculumVitae = new CurriculumVitae(null, hash, cV);
        Student student = new Student(null, firstname, lastname, DegreeOrgramm, dateOfBirth, Integer.parseInt(matricalnumber), user, curriculumVitae);

        user.setPicture(picture);

        SecurityContext securityContext = SecurityContextHolder.getContext();
        this.updateRole(securityContext, Roles.STUDENT);

        this.studentRepository.save(student);
        this.userRepository.save(user);

        return EnumSet.noneOf(ProfileCreationError.class);
    }

    public void createCompanyProfile(User user) throws ProfileAlreadyExistsException {
        this.checkUser(user);

        Company company = new Company(null, "Company", "Indutry",
                null, null, null, null,
                null, null, 0.0D, 0, user);

        SecurityContext securityContext = SecurityContextHolder.getContext();
        this.updateRole(securityContext, Roles.COMPANY);

        this.companyRepository.save(company);
    }
    public StudentDTO getStudentByUser(User user){
        return new StudentDTO();
/*        return StudentFactory.createStudentDTO(studentRepository.findStudentByUser(user), user);*/
    }

    public CompanyDTO getCompanyByUser(User user) {
        return new CompanyDTO();
/*        return CompanyFactory.createCompanyDTO(companyRepository.findCompanyByUser(user));*/
    }

    public void updateProfile(StudentDTO studentDTO) {
        Student student = StudentFactory.createStudent(studentDTO);
        Contact contact = ContactFactory.createContact(studentDTO);
        studentRepository.save(student);
        contactRepository.save(contact);

    }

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

    private void checkUser(User user) throws ProfileAlreadyExistsException {
        boolean isCompany = this.companyRepository.existsByUserUserId(user.getUserId());
        boolean isStudent = this.studentRepository.existsByUserUserId(user.getUserId());

        if(isCompany || isStudent) throw new ProfileAlreadyExistsException();
    }

    private void updateRole(SecurityContext securityContext, String role) {
        SimpleGrantedAuthority authority = new SimpleGrantedAuthority("ROLE_" + role);
        List<SimpleGrantedAuthority> updatedAuthorities = new ArrayList<>();
        updatedAuthorities.add(authority);

        securityContext.setAuthentication(
                new UsernamePasswordAuthenticationToken(
                        SecurityContextHolder.getContext().getAuthentication().getPrincipal(),
                        SecurityContextHolder.getContext().getAuthentication().getCredentials(),
                        updatedAuthorities)
        );
    }


}
