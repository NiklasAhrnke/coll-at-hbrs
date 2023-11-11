package de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos;

import lombok.Data;

import java.time.Instant;

@Data
public class ApplicationDTO {
    private String title;
    private CurriculumVitaeDTO curriculumVitae;
    private String applicationLetter;
    private AdvertisementDTO advertisement;
    private StudentDTO student;
    private Instant creationDate;
}
