package de.hbrs.inf.inf_se2_wise23_teamname_not_found.control;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.ApplicationDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.StudentDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Advertisement;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Application;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.CurriculumVitae;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Student;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.factories.ApplicationFactory;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.AdvertisementRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.ApplicationRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.CurriculumVitaeRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.StudentRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.ApplicationError;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.PatternType;

import lombok.AllArgsConstructor;
import lombok.NonNull;

import org.bouncycastle.util.encoders.Hex;

import org.springframework.stereotype.Component;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Instant;
import java.time.LocalDate;
import java.util.*;
import java.util.regex.Pattern;

@Component
@AllArgsConstructor
public class ApplicationControl {

    private final AdvertisementRepository advertisementRepository;
    private final ApplicationRepository applicationRepository;
    private final CurriculumVitaeRepository curriculumVitaeRepository;
    private final StudentRepository studentRepository;

    public Set<ApplicationError> apply(@NonNull StudentDTO studentDTO, String advertisementUUID, String applicationLetter, byte[] cV) {
        Set<ApplicationError> errors = EnumSet.noneOf(ApplicationError.class);

        Student student = this.studentRepository.findStudentByUser_UserId(studentDTO.getUserId());

        Pattern pattern = Pattern.compile(PatternType.getUUID_PATTERN());

        if (advertisementUUID == null || !pattern.matcher(advertisementUUID).matches()) {
            errors.add(ApplicationError.INVALID_ADVERTISEMENT_ID);
            return errors;
        }

        if (!this.advertisementRepository.existsByAdvertisementId(UUID.fromString(advertisementUUID))) {
            errors.add(ApplicationError.Advertisement_Does_Not_Exist);
        }

        if (this.applicationRepository.existsByAdvertisement_AdvertisementIdAndStudent_StudentId(UUID.fromString(advertisementUUID), studentDTO.getStudentId())) {
            errors.add(ApplicationError.Already_Applied);
        }

        Advertisement advertisement = this.advertisementRepository.findAdvertisementByAdvertisementId(UUID.fromString(advertisementUUID));

        /*if(subject == null || subject.isEmpty()) {
            errors.add(ApplicationError.Subject_IS_EMPTY);
        }*/

        if (applicationLetter == null || applicationLetter.isEmpty()) {
            errors.add(ApplicationError.DESCRIPTION_IS_EMPTY);
        }

        if (!errors.isEmpty()) {
            return errors;
        }

        CurriculumVitae curriculumVitae = null;

        //Check if cV was submitted, if not check if Global cV exists. If both Fail -> Error
        if (cV == null) {
            //Check if Global was uploaded
            if (student.getCurriculumVitae() != null) {
                curriculumVitae = student.getCurriculumVitae();
            }

        } else {
            String fileHash;

            try {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                byte[] byteHash = messageDigest.digest(cV);
                fileHash = new String(Hex.encode(byteHash));

            } catch (NoSuchAlgorithmException e) {
                throw new RuntimeException(e);
            }

            //Check if same cV exists. If so use that to avoid duplicates in Database
            if (!this.curriculumVitaeRepository.existsByHash(fileHash)) {
                CurriculumVitae tmpcV = new CurriculumVitae(null, fileHash, cV);
                this.curriculumVitaeRepository.save(tmpcV);
                curriculumVitae = tmpcV;

            } else {
                curriculumVitae = this.curriculumVitaeRepository.findCurriculumVitaeByHash(fileHash);
            }
        }

        if (!errors.isEmpty()) {
            return errors;
        }

        Application application = new Application(null, advertisement.getTitle(), curriculumVitae, applicationLetter, advertisement, student, LocalDate.now());

        this.applicationRepository.save(application);

        //TODO trigger Notification of Client of Successfully applying
        return errors;
    }

    public List<ApplicationDTO> getApplicationsOfCompany(UUID companyID) {
        List<Application> applicationList = this.applicationRepository.findApplicationsByAdvertisement_Company_CompanyId(companyID);
        return ApplicationFactory.createMultipleApplicationDTO(applicationList);
    }

    public List<ApplicationDTO> getApplicationsOfStudent(UUID studentID) {
        List<Application> applicationList = this.applicationRepository.findApplicationsByStudent_StudentId(studentID);
        return ApplicationFactory.createMultipleApplicationDTO(applicationList);
    }
}
