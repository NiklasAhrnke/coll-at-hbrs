package de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.AdvertisementCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

import java.util.UUID;
@Component
public interface AdvertisementCategoryRepository extends JpaRepository<AdvertisementCategory, UUID> {

    AdvertisementCategory findAdvertisementCategoriesByAdvertisementCategoryId(UUID advertisementId);
}
