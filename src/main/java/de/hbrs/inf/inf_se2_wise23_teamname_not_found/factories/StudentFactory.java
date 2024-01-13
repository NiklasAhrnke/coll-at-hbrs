package de.hbrs.inf.inf_se2_wise23_teamname_not_found.factories;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.StudentDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.*;
import lombok.NoArgsConstructor;

@NoArgsConstructor
public class StudentFactory {
    public static Student createStudent(StudentDTO studentDTO) {
        return new Student(
                studentDTO.getStudentId(),
                studentDTO.getFirstName(),
                studentDTO.getLastName(),
                studentDTO.getDegreeProgram(),
                studentDTO.getDateOfBirth(),
                studentDTO.getRegistrationNumber(),
                UserFactory.createUser(studentDTO),
                CurriculumVitaeFactory.createCurriculumVitae(studentDTO)
        );
    }

    public static StudentDTO createStudentDTO(Student student, User user, Contact contact, Address address, CurriculumVitae curriculumVitae) {
        return new StudentDTO(
                student.getStudentId(),
                student.getFirstName(),
                student.getLastName(),
                student.getDegreeProgram(),
                student.getDateOfBirth(),
                student.getRegistrationNumber(),
                user.getUserId(),
                user.getUsername(),
                user.getPassword(),
                user.getDescription(),
                user.getPicture(),
                user.getDeprecated(),
                contact.getContactId(),
                contact.getEmail(),
                contact.getPhone_number(),
                address.getAddressId(),
                address.getStreet(),
                address.getHouseNumber(),
                address.getPostalCode(),
                address.getTown(),
                curriculumVitae == null ? null : curriculumVitae.getCurriculumVitaeId(),
                curriculumVitae == null ? null : curriculumVitae.getHash(),
                curriculumVitae == null ? null : curriculumVitae.getCurriculumVitaeData()
        );
    }
}
