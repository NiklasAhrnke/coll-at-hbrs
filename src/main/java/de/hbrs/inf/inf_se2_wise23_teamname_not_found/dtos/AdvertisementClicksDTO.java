package de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AdvertisementClicksDTO {
    private StudentDTO student;
    private CompanyDTO company;
    private AdvertisementDTO advertisement;
    private Instant clickDate;
    private Integer clickCount;
}
