package de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.StudentDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Student;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public interface StudentRepository extends JpaRepository<Student, UUID> {
    StudentDTO findStudentByStudentId(UUID studentId);

    boolean existsByUserUserId(UUID userId);
    Student findStudentByUser(User user);
}
