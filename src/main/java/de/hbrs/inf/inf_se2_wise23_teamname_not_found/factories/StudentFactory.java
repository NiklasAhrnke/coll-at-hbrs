package de.hbrs.inf.inf_se2_wise23_teamname_not_found.factories;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.StudentDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Student;
import lombok.NoArgsConstructor;

@NoArgsConstructor
public class StudentFactory {
    public static Student createStudent(StudentDTO studentDTO) {
        Student student = new Student();
        student.setFirstName(studentDTO.getFirstName());
        student.setLastName(studentDTO.getLastName());
        student.setDegreeProgram(studentDTO.getDegreeProgram());
        student.setDateOfBirth(studentDTO.getDateOfBirth());
        student.setRegistrationNumber(studentDTO.getRegistrationNumber());
        student.setUser(UserFactory.createUser(studentDTO.getUser()));
        student.setCurriculumVitae(CurriculumVitaeFactory.createCurriculumVitae(studentDTO.getCurriculumVitae()));

        return student;
    }
}
