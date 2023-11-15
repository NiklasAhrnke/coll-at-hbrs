package de.hbrs.inf.inf_se2_wise23_teamname_not_found.control;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.ProfileAlreadyExists;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.CompanyDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.StudentDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Company;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.CurriculumVitae;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Student;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.User;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.factories.CompanyFactory;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.factories.StudentFactory;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.CompanyRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.StudentRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Component
public class ProfileControl {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CompanyRepository companyRepository;

    public void createStudentProfile(User user) throws ProfileAlreadyExists {
        this.checkUser(user);

        CurriculumVitae curriculumVitae = new CurriculumVitae(null, "", new byte[(byte) 0]);
        Student student = new Student(null, "Firstname", "LastName", "DegreeProgramm", Instant.now(), 1, user, curriculumVitae);

        SecurityContext securityContext = SecurityContextHolder.getContext();
        this.updateRole(securityContext);

        this.studentRepository.save(student);
    }

    public void createCompanyProfile(User user) throws ProfileAlreadyExists {
        this.checkUser(user);

        Company company = new Company(null, "Company", "Indutry",
                null, null, null, null,
                null, null, 0.0D, 0, user);

        SecurityContext securityContext = SecurityContextHolder.getContext();
        this.updateRole(securityContext);

        this.companyRepository.save(company);
    }
    public StudentDTO getStudentByUser(User user){
        StudentDTO studentDTO = StudentFactory.createStudentDTO(studentRepository.findStudentByUser(user));
        return studentDTO;
    }

    public CompanyDTO getCompanyByUser(User user) {
        CompanyDTO companyDTO = CompanyFactory.createCompanyDTO(companyRepository.findCompanyByUser(user));
        return companyDTO;
    }

    public void updateProfile(StudentDTO studentDTO) {
        Student student = StudentFactory.createStudent(studentDTO);
        studentRepository.save(student);
    }

    public void updateProfile(CompanyDTO companyDTO){
        Company company = CompanyFactory.createCompany(companyDTO);
        companyRepository.save(company);
    }

    private void checkUser(User user) throws ProfileAlreadyExists {
        boolean isCompany = this.companyRepository.existsByUserUserId(user.getUserId());
        boolean isStudent = this.studentRepository.existsByUserUserId(user.getUserId());

        if(isCompany || isStudent) throw new ProfileAlreadyExists();
    }



    private void updateRole(SecurityContext securityContext) {
        SimpleGrantedAuthority authority = new SimpleGrantedAuthority("ROLE_USER");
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
