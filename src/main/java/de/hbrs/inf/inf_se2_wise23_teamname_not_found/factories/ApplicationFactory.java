package de.hbrs.inf.inf_se2_wise23_teamname_not_found.factories;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.ApplicationDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Application;
import lombok.NoArgsConstructor;

@NoArgsConstructor
public class ApplicationFactory {
    public static Application createApplication(ApplicationDTO applicationDTO) {
        Application application = new Application();
        application.setTitle(applicationDTO.getTitle());
        application.setCurriculumVitae(CurriculumVitaeFactory.createCurriculumVitae(applicationDTO.getCurriculumVitae()));
        application.setApplicationLetter(applicationDTO.getApplicationLetter());
        application.setAdvertisement(AdvertisementFactory.createAdvertisement(applicationDTO.getAdvertisement()));
        application.setStudent(StudentFactory.createStudent(applicationDTO.getStudent()));
        application.setCreationDate(applicationDTO.getCreationDate());

        return application;
    }
}
