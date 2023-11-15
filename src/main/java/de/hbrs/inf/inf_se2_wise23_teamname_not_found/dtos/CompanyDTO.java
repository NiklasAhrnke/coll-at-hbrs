package de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos;

import lombok.*;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CompanyDTO {
    @Setter
    @Getter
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
    private UserDTO user;



}
