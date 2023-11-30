package de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos;

import lombok.*;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CompanyDTO {
    // attributes of company entity
    private UUID companyID;
    private String name;
    private String industry;
    private String socialMediaLinkedIn;
    private String socialMediaXing;
    private String socialMediaX;
    private String socialMediaInstagram;
    private String socialMediaFacebook;
    private String socialMediaTikTok;
    private Double rating;
    private Integer ratingNumber;

    // attributes of user entity
    private UUID userId;
    private String username;
    private String password;
    private String description;
    private byte[] picture;
    private Boolean deprecated;

    // attributes of contact entity
    private UUID contactId;
    private String email;
    private String phone_number;

    // attributes of address entity
    private UUID addressId;
    private String street;
    private String houseNumber;
    private String postalCode;
    private String town;
}
