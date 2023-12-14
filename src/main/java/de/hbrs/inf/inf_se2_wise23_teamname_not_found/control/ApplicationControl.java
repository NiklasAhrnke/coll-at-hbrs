package de.hbrs.inf.inf_se2_wise23_teamname_not_found.control;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.AdvertisementDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.StudentDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Advertisement;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Application;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.CurriculumVitae;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Student;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.factories.AdvertisementFactory;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.factories.StudentFactory;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.AdvertisementRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.ApplicationRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.CurriculumVitaeRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.ApplicationError;
import lombok.AllArgsConstructor;
import lombok.NonNull;
import org.bouncycastle.util.encoders.Hex;
import org.springframework.stereotype.Component;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Instant;
import java.util.EnumSet;
import java.util.Set;

@Component
@AllArgsConstructor
public class ApplicationControl {

    private final AdvertisementRepository advertisementRepository;
    private final ApplicationRepository applicationRepository;
    private final CurriculumVitaeRepository curriculumVitaeRepository;

    public Set<ApplicationError> apply(StudentDTO studentDTO, AdvertisementDTO advertisementDTO, String subject, String applicationLetter, byte[] cV){
        Student student = StudentFactory.createStudent(studentDTO);
        Advertisement advertisement = AdvertisementFactory.createAdvertisement(advertisementDTO);
        Set<ApplicationError> errors = this.apply(student, advertisement, subject, applicationLetter, cV);
        return errors;
    }

    private Set<ApplicationError> apply(@NonNull Student student, @NonNull Advertisement advertisement, String subject, String applicationLetter, byte[] cV) {
        Set<ApplicationError> errors = EnumSet.noneOf(ApplicationError.class);
        if(!this.advertisementRepository.existsByAdvertisementId(advertisement.getAdvertisementId())) {
            errors.add(ApplicationError.Advertisement_Does_Not_Exist);
        }

        if(this.applicationRepository.existsByAdvertisement_AdvertisementIdAndStudent_StudentId(advertisement.getAdvertisementId(), student.getStudentId())) {
            errors.add(ApplicationError.Already_Applied);
        }

        String fileHash;

        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            byte[] byteHash = messageDigest.digest(cV);
            fileHash = new String(Hex.encode(byteHash));

        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }

        CurriculumVitae curriculumVitae = null;

        //Check if cV was submitted, if not check if Global cV exists. If both Fail -> Error
        if(cV == null) {
            //Check if Global was uploaded
            if(student.getCurriculumVitae() == null) {
                errors.add(ApplicationError.No_cV_found);

            } else {
                curriculumVitae = student.getCurriculumVitae();
            }

        } else {
            //Check if same cV exists. If so use that to avoid duplicates in Database
            if(!this.curriculumVitaeRepository.existsByHash(fileHash)) {
                curriculumVitae = new CurriculumVitae(null, fileHash, cV);
                this.curriculumVitaeRepository.save(curriculumVitae);

            } else {
                curriculumVitae = this.curriculumVitaeRepository.findCurriculumVitaeByHash(fileHash);
            }
        }

        if(!errors.isEmpty()) {
            return errors;
        }

        Application application = new Application(null, subject, curriculumVitae, applicationLetter, advertisement, student, Instant.now());

        this.applicationRepository.save(application);

        return errors;
    }
}
