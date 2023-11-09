package de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Address;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Contact;

import java.util.UUID;

public interface UserDTO {

    UUID getUserID();
    void setUserID(UUID uuid);

    String getUsername();
    void setUsername(String username);

    String getPassword();
    void setPassword(String password);

    String getDescription();
    void setDescription(String description);

    byte[] getPicture();
    void setPicture(byte[] picture);

    boolean isDeprecated();
    void setDeprecated(boolean deprecated);

    Contact getContact();
    void setContact(Contact contact);

    Address getAddress();
    void setAddress(Address address);
}
