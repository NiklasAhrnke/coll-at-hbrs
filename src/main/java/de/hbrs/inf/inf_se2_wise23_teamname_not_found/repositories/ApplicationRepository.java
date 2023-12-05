package de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Application;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
public interface ApplicationRepository extends JpaRepository<Application, UUID> {
    List<Application> findApplicationsByAdvertisement_Company_CompanyId(UUID companyId);
    List<Application> findApplicationsByAdvertisement_AdvertisementId(UUID advertisementId);
    List<Application> findApplicationsByStudent_StudentId(UUID studentId);
    Application findApplicationByApplicationId(UUID applicationId);
    void deleteApplicationByApplicationId(UUID applicationId);

    boolean existsByAdvertisement_AdvertisementIdAndStudent_StudentId(UUID advertisementID, UUID studentID);
}
