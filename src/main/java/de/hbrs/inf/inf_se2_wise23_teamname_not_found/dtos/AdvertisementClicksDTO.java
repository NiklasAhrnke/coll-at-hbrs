package de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos;

import lombok.Data;

import java.time.Instant;

@Data
public class AdvertisementClicksDTO {
    private StudentDTO student;
    private CompanyDTO company;
    private AdvertisementDTO advertisement;
    private Instant clickDate;
    private Integer clickCount;
}
