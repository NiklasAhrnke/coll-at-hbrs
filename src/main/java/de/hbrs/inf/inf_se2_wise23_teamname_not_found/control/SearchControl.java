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
    private List<AdvertisementDTO> searchAdvertisementByTerm(String searchTerm) throws EmptySearchException {
        // Ergebnisse nach Titeln
        List<AdvertisementDTO> advertisementDTOs;
        List<Advertisement> advertisementEntities;

        // finde alle passenden Anzeigen
        advertisementDTOs = new ArrayList<AdvertisementDTO>();
        advertisementEntities = advertisementRepository.findByWorkDescriptionContainingIgnoreCaseOrTitleContainingIgnoreCase(searchTerm, searchTerm);

        // wandel alle gefundenen Anzeigen in DTOs um
        if(advertisementEntities.size() != 0) {
            for (Advertisement advertisement : advertisementEntities) {
                advertisementDTOs.add(AdvertisementFactory.createAdvertisementDTO(advertisement));
            }
        }

        return advertisementDTOs;
    }

    //Eingabe in Suche sucht nach Titel und Tätigkeitsbeschreibung
    private List<AdvertisementDTO> searchAdvertisementByLocation(String location) throws EmptySearchException {
        // Ergebnisse nach Titeln
        List<AdvertisementDTO> advertisementDTOs;
        List<Advertisement> advertisementEntities;

        // finde alle passenden Anzeigen
        advertisementDTOs = new ArrayList<AdvertisementDTO>();
        advertisementEntities = advertisementRepository.findAdvertisementsByAddress_TownIgnoreCase(location);

        // wandel alle gefundenen Anzeigen in DTOs um
        if(advertisementEntities.size() != 0) {
            for (Advertisement advertisement : advertisementEntities) {
                advertisementDTOs.add(AdvertisementFactory.createAdvertisementDTO(advertisement));
            }
        }
        // zusammengefügte Suchergebnisse
        return advertisementDTOs;
    }

    public List<AdvertisementDTO> searchResults(String searchTerm, String location) throws EmptySearchException {
        List<AdvertisementDTO> resultsCombined;
        List<AdvertisementDTO> locationResults;

        // komplett leere Suche abfangen
        if((searchTerm == null || searchTerm.isEmpty())
            & (location == null || location.isEmpty())){
            throw new EmptySearchException();
        }

        // erst Suchergebnisse nach Titel oder Beschreibung
        resultsCombined = this.searchAdvertisementByTerm(searchTerm);
        // suchen nach Städten
        locationResults = this.searchAdvertisementByLocation(location);

        // füge die Ergebnisse zusammen (Duplikate vermeiden)
        for (AdvertisementDTO result : locationResults) {
            if (!(resultsCombined.contains(result))) {
                resultsCombined.add(result);
            }
        }
        // zusammengefügte Suchergebnisse
        return resultsCombined;
    }




}
