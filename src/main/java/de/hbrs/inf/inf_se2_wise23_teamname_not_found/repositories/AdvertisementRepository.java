package de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Advertisement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
public interface AdvertisementRepository extends JpaRepository<Advertisement, UUID> {
    List<Advertisement> findAdvertisementsByTitleContains(String title);
    List<Advertisement> findAdvertisementsByAdvertisementCategory_AdvertisementCategoryId(UUID advertisementCategoryId);
    List<Advertisement> findAdvertisementsByAddress_TownIgnoreCase(String town);
    List<Advertisement> findAdvertisementsByCompany_CompanyId(UUID companyId);
    List<Advertisement> findAdvertisementsByEmploymentType_EmploymentTypeId(UUID employmentTypeId);
    Advertisement findAdvertisementByAdvertisementId(UUID advertisementId);
    @Query("SELECT a FROM Advertisement a WHERE a.workDescription LIKE %:term% OR a.title LIKE %:term%")
    List<Advertisement> findByWorkDescriptionOrTitleContaining(String term);
}
