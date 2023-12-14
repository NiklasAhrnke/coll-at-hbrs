package de.hbrs.inf.inf_se2_wise23_teamname_not_found.control;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.EmptySearchException;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.AdvertisementDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Advertisement;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.factories.AdvertisementFactory;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.AdvertisementRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class SearchControl {

    @Autowired
    AdvertisementRepository advertisementRepository;

    //Eingabe in Suche sucht nach Titel und Tätigkeitsbeschreibung
    private List<AdvertisementDTO> searchAdvertisementByTerm(String searchTerm) {
        List<Advertisement> advertisementEntities = new ArrayList<>();
        List<AdvertisementDTO> advertisementDTOs = new ArrayList<>();

        if(searchTerm != null & !searchTerm.isEmpty()) {
            advertisementEntities = advertisementRepository.findByWorkDescriptionContainingIgnoreCaseOrTitleContainingIgnoreCase(searchTerm, searchTerm);
        }
        for (Advertisement advertisement : advertisementEntities) {
                advertisementDTOs.add(AdvertisementFactory.createAdvertisementDTO(advertisement));
        }
        return advertisementDTOs;
    }

    //Eingabe in Suche sucht nach Titel und Tätigkeitsbeschreibung
    private List<AdvertisementDTO> searchAdvertisementByLocation(String location) {
        List<Advertisement> advertisementEntities = new ArrayList<>();
        List<AdvertisementDTO> advertisementDTOs = new ArrayList<>();

        if(location != null & !location.isEmpty()) {
            advertisementEntities = advertisementRepository.findByAddressTownContainingIgnoreCase(location);
        }
        for (Advertisement advertisement : advertisementEntities) {
            advertisementDTOs.add(AdvertisementFactory.createAdvertisementDTO(advertisement));
        }
        return advertisementDTOs;
    }

    public List<AdvertisementDTO> searchResults(String searchTerm, String location) throws EmptySearchException {
        List<AdvertisementDTO> resultsCombined = new ArrayList<>();
        List<AdvertisementDTO> locationResults = new ArrayList<>();

        if((searchTerm == null || searchTerm.isEmpty())
            & (location == null || location.isEmpty())){
            throw new EmptySearchException();
        }
        resultsCombined = this.searchAdvertisementByTerm(searchTerm);
        locationResults = this.searchAdvertisementByLocation(location);

        for (AdvertisementDTO result : locationResults) {
                if (!resultsCombined.contains(result)) {
                    resultsCombined.add(result);
                }
            }
        return resultsCombined;
    }




}
