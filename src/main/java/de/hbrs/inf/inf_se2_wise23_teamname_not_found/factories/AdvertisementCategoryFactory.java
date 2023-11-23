package de.hbrs.inf.inf_se2_wise23_teamname_not_found.factories;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.AdvertisementCategoryDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.AdvertisementCategory;
import lombok.NoArgsConstructor;

@NoArgsConstructor
public class AdvertisementCategoryFactory {
    public static AdvertisementCategory createAdvertisementCategory(AdvertisementCategoryDTO advertisementCategoryDTO) {
        AdvertisementCategory advertisementCategory = new AdvertisementCategory();
        advertisementCategory.setName(advertisementCategoryDTO.getName());

        return advertisementCategory;
    }

    public static AdvertisementCategoryDTO createAdvertisementCategoryDTO (AdvertisementCategory advertisementCategory){
        AdvertisementCategoryDTO advertisementCategoryDTO = new AdvertisementCategoryDTO();
        advertisementCategoryDTO.setName(advertisementCategory.getName());

        return advertisementCategoryDTO;
    }
}
