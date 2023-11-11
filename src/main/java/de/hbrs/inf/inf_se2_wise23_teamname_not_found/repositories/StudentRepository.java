package de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.StudentDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public interface StudentRepository extends JpaRepository<Student, UUID> {
    void saveStudent(Student student);
    StudentDTO findStudentByStudentId(UUID studentId);
    void updateStudentByStudentId(UUID studentId, Student student);
}
