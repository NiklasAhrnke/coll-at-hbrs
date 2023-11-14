package de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApplicationDTO {
    private String title;
    private CurriculumVitaeDTO curriculumVitae;
    private String applicationLetter;
    private AdvertisementDTO advertisement;
    private StudentDTO student;
    private Instant creationDate;
}
