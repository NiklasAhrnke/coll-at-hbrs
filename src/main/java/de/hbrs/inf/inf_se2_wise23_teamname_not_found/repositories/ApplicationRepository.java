package de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.ApplicationDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Application;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
public interface ApplicationRepository extends JpaRepository<Application, UUID> {
    void saveApplication(Application application);
    List<ApplicationDTO> findApplicationsByAdvertisement_Company_CompanyId(UUID companyId);
    List<ApplicationDTO> findApplicationsByAdvertisement_AdvertisementId(UUID advertisementId);
    List<ApplicationDTO> findApplicationsByStudent_StudentId(UUID studentId);
    ApplicationDTO findApplicationBy(UUID applicationId);
    void deleteApplicationByApplicationId(UUID applicationId);
}
