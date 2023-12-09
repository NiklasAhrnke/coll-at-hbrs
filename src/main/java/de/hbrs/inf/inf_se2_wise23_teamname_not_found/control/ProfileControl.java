package de.hbrs.inf.inf_se2_wise23_teamname_not_found.control;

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

import lombok.AllArgsConstructor;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class ProfileControl {

    private final UserRepository userRepository;
    private final StudentRepository studentRepository;
    private final CompanyRepository companyRepository;
    private final ContactRepository contactRepository;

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
}
