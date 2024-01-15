package de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AdvertisementDTO {
    private String title;

    private Instant creationDate;
    private Instant startOffDate;
    private ContactDTO contact;
    private AddressDTO address;
    private CompanyDTO company;
    private String qualifications;
    private String workDescription;
    private String benefits;
    private String workHours;
    private Double minSalary;
    private Double maxSalary;

    //EmploymentType Attributes
    private EmploymentTypeDTO employmentType;
    private String employment_type_name;
    private UUID employment_type_id;

    //AdvertisementCategory Attributes
    private AdvertisementCategoryDTO advertisementCategory;
    private long advertisement_category_name;
    private UUID advertisement_category_id;
    public String getAdvertisement_catergory_asString(String[] categories){
        return categories[(int) advertisement_category_name];
    }
}
