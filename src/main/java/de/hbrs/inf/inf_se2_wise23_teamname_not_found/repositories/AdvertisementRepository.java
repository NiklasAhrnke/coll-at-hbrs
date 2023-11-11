package de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.AdvertisementDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Advertisement;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.AdvertisementCategory;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Company;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
public interface AdvertisementRepository extends JpaRepository<Advertisement, UUID> {
    void saveAdvertisement(Advertisement advertisement);
    List<AdvertisementDTO> findAdvertisementsByTitleContains(String title);
    List<AdvertisementDTO> findAdvertisementsByAdvertisementCategory_AdvertisementCategoryId(UUID advertisementCategoryId);
    List<AdvertisementDTO> findAdvertisementsByAddress_Town(String town);
    List<AdvertisementDTO> findAdvertisementsByCompany_CompanyId(UUID companyId);
    List<AdvertisementDTO> findAdvertisementsByEmploymentType_EmploymentTypeId(UUID employmentTypeId);
    AdvertisementDTO findAdvertisementBy(UUID advertisementId);
    void updateAdvertisementByAdvertisementId(UUID advertisementId, Advertisement advertisement);
}
