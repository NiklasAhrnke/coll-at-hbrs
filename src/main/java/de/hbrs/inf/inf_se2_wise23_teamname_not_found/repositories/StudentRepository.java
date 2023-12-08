package de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Student;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public interface StudentRepository extends JpaRepository<Student, UUID> {
    Student findStudentByStudentId(UUID studentId);
    Student findStudentByUser_UserId(UUID userId);
    boolean existsByUserUserId(UUID userId);
    boolean existsStudentByRegistrationNumber(Integer registrationNumber);
    Student findStudentByUser(User user);
}
