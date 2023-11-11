package de.hbrs.inf.inf_se2_wise23_teamname_not_found.factories;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.UserDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Address;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.User;

public class UserFactory {
    public static User createUser(UserDTO userDTO) {
        User user = new User();
        user.setUsername(userDTO.getUsername());
        user.setPassword(userDTO.getPassword());
        user.setDescription(userDTO.getDescription());
        user.setPicture(userDTO.getPicture());
        user.setDeprecated(userDTO.getDeprecated());
        user.setContact(ContactFactory.createContact(userDTO.getContact()));
        user.setAddress(AddressFactory.createAddress(userDTO.getAddress()));

        return user;
    }
}
