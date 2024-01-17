package de.hbrs.inf.inf_se2_wise23_teamname_not_found.factories;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.ApplicationDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Application;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.stream.Collectors;
import java.util.ArrayList;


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

    public static ApplicationDTO createApplicationDTO(Application application) {
        return new ApplicationDTO(
                application.getTitle(),
                application.getCurriculumVitae() == null ? null : CurriculumVitaeFactory.createCurriculumVitaeDTO(application.getCurriculumVitae()),
                application.getApplicationLetter(),
                AdvertisementFactory.createAdvertisementDTO(application.getAdvertisement()),
                StudentFactory.createStudentDTO(
                        application.getStudent(),
                        application.getStudent().getUser(),
                        application.getStudent().getUser().getContact(),
                        application.getStudent().getUser().getAddress(),
                        application.getStudent().getCurriculumVitae()),
                application.getCreationDate()
        );
    }

    public static List<ApplicationDTO> createMultipleApplicationDTO(List<Application> applicationList) {
        return applicationList.stream().map(ApplicationFactory::createApplicationDTO).collect(Collectors.toCollection(ArrayList::new));
    }
}
