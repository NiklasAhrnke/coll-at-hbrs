package de.hbrs.inf.inf_se2_wise23_teamname_not_found.factories;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.AdvertisementClicksDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.AdvertisementClicks;
import lombok.NoArgsConstructor;

@NoArgsConstructor
public class AdvertisementClicksFactory {
    public static AdvertisementClicks createAdvertisementClicks(AdvertisementClicksDTO advertisementClicksDTO) {
        AdvertisementClicks advertisementClicks = new AdvertisementClicks();
        advertisementClicks.setStudent(StudentFactory.createStudent(advertisementClicksDTO.getStudent()));
        advertisementClicks.setCompany(CompanyFactory.createCompany(advertisementClicksDTO.getCompany()));
        advertisementClicks.setAdvertisement(AdvertisementFactory.createAdvertisement(advertisementClicksDTO.getAdvertisement()));
        advertisementClicks.setClickDate(advertisementClicksDTO.getClickDate());
        advertisementClicks.setClickCount(advertisementClicksDTO.getClickCount());

        return advertisementClicks;
    }
}
