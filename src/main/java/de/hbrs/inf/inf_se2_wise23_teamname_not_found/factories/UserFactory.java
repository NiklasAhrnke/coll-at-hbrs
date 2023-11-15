package de.hbrs.inf.inf_se2_wise23_teamname_not_found.factories;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.UserDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.User;
import lombok.NoArgsConstructor;

@NoArgsConstructor
public class UserFactory {
    public static User createUser(UserDTO userDTO) {
        User user = new User();
        user.setUserId(userDTO.getUserId());
        user.setUsername(userDTO.getUsername());
        user.setPassword(userDTO.getPassword());
        user.setDescription(userDTO.getDescription());
        user.setPicture(userDTO.getPicture());
        user.setDeprecated(userDTO.getDeprecated());
        user.setContact(ContactFactory.createContact(userDTO.getContact()));
        user.setAddress(AddressFactory.createAddress(userDTO.getAddress()));

        return user;
    }
    public static UserDTO createUserDTO(User user){
        UserDTO userDTO = new UserDTO();
        userDTO.setUserId(user.getUserId());
        userDTO.setUsername(user.getUsername());
        userDTO.setPassword(user.getPassword());
        userDTO.setDescription(user.getDescription());
        userDTO.setPicture(user.getPicture());
        userDTO.setDeprecated(user.getDeprecated());
        userDTO.setContact(ContactFactory.createContactDTO(user.getContact()));
        userDTO.setAddress(AddressFactory.createAddressDTO(user.getAddress()));
        return userDTO;
    }
}
