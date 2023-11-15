package de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos;

import lombok.*;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {
    @Setter
    @Getter
    private UUID userId;
    private String username;
    private String password;
    private String description;
    private byte[] picture;
    private Boolean deprecated;
    private ContactDTO contact;
    private AddressDTO address;
}
