package de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AdvertisementDTO {
    private String title;
    private AdvertisementCategoryDTO advertisementCategory;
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
    private EmploymentTypeDTO employmentType;
}
