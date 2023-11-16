package de.hbrs.inf.inf_se2_wise23_teamname_not_found.factories;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.StudentDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Student;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.User;
import lombok.NoArgsConstructor;

@NoArgsConstructor
public class StudentFactory {
    public static Student createStudent(StudentDTO studentDTO) {
        Student student = new Student();
        student.setStudentId(studentDTO.getStudentId());
        student.setFirstName(studentDTO.getFirstName());
        student.setLastName(studentDTO.getLastName());
        student.setDegreeProgram(studentDTO.getDegreeProgram());
        student.setDateOfBirth(studentDTO.getDateOfBirth());
        student.setRegistrationNumber(studentDTO.getRegistrationNumber());
        student.setUser(UserFactory.createUser(studentDTO.getUser()));
        student.setCurriculumVitae(CurriculumVitaeFactory.createCurriculumVitae(studentDTO.getCurriculumVitae()));

        return student;
    }
    public static StudentDTO createStudentDTO(Student student, User user){
        StudentDTO studentDTO = new StudentDTO();
        studentDTO.setStudentId(student.getStudentId());
        studentDTO.setFirstName(student.getFirstName());
        studentDTO.setLastName(student.getLastName());
        studentDTO.setDegreeProgram(student.getDegreeProgram());
        studentDTO.setDateOfBirth(student.getDateOfBirth());
        studentDTO.setRegistrationNumber(student.getRegistrationNumber());
        studentDTO.setUser(UserFactory.createUserDTO(student.getUser()));
        studentDTO.setCurriculumVitae(CurriculumVitaeFactory.createCurriculumVitaeDTO(student.getCurriculumVitae()));
        studentDTO.setUserId(user.getUserId());
        studentDTO.setUsername(user.getUsername());
        studentDTO.setPassword(user.getPassword());
        studentDTO.setDescription(user.getDescription());
        studentDTO.setPicture(user.getPicture());
        studentDTO.setDeprecated(user.getDeprecated());
        studentDTO.setContact(ContactFactory.createContactDTO(user.getContact()));
        studentDTO.setAddress(AddressFactory.createAddressDTO(user.getAddress()));
        return studentDTO;
    }
}
