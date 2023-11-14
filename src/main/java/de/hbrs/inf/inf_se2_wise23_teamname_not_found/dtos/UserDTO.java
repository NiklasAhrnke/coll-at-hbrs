package de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@NoArgsConstructor
@AllArgsConstructor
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
