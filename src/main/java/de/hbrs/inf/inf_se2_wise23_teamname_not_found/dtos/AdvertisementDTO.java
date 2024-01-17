package de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.views.company.CompanyMainView;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AdvertisementDTO {
    private UUID advertisementID;
    private String title;
    private LocalDate creationDate;
    private LocalDate startOffDate;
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
    private long employment_type_name;
    private UUID employment_type_id;

    //AdvertisementCategory Attributes
    private AdvertisementCategoryDTO advertisementCategory;
    private long advertisement_category_name;
    private UUID advertisement_category_id;

    public String getAdvertisement_category_name_AsString(String[] category) {
        System.out.println(category[(int)advertisementCategory.getName()]);
        return category[(int)advertisementCategory.getName()];
    }
}
