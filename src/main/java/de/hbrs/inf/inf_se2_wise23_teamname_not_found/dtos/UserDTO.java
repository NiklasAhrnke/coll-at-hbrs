package de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos;

import lombok.Data;
import lombok.Setter;

@Data
public class UserDTO {
    @Setter
    private String username;
    private String password;
    private String description;
    private byte[] picture;
    private Boolean deprecated;
    private ContactDTO contact;
    private AddressDTO address;
}
