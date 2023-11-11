package de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.UserDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public interface UserRepository extends JpaRepository<User, UUID> {
    void saveUser(User user);
    UserDTO findUserByUserId(UUID userId);
    UserDTO findUserByUsername(String username);
    void updateUserByUserId(UUID userId, User user);
}
