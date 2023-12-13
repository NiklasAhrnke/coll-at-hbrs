package de.hbrs.inf_se2_wise23_teamname_not_found.junitTests;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.SearchControl;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.EmptySearchException;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.*;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Advertisement;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.AdvertisementCategory;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Contact;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.EmploymentType;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.factories.AdvertisementFactory;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.*;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;


import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class SearchControlTests {

    @Mock
    private AdvertisementRepository advertisementRepository;

    @InjectMocks
    private SearchControl searchControl;

    @DisplayName("searchResults throws EmptySearchException when searchTerm is null or empty")
    @Test
    void testSearchResultsThrowException() {
        assertThrows(EmptySearchException.class, () -> searchControl.searchResults(null, null));
        assertThrows(EmptySearchException.class, () -> searchControl.searchResults("", null));
        assertThrows(EmptySearchException.class, () -> searchControl.searchResults(null, ""));
        assertThrows(EmptySearchException.class, () -> searchControl.searchResults("", ""));

    }

    @DisplayName("searchResults returns empty list when no results are found")
    @Test
    void testSearchResultsReturnsEmptyList() {
        try {
            assertEquals(new ArrayList<AdvertisementDTO>(), searchControl.searchResults("test", "test"));
        } catch (EmptySearchException e) {
            fail();
        }
    }

    @DisplayName("searchResults returns list of AdvertisementDTOs when results are found by Term")
    @Test
    void testSearchAdvertisementByTerm() {
        try {
            List<Advertisement> advertisements = new LinkedList<>();
            List<AdvertisementDTO> advertisementDTOS = new ArrayList<>();
            Advertisement advertisement = new Advertisement();
            advertisement.setAdvertisementCategory(new AdvertisementCategory());
            advertisement.setContact(new Contact());
            advertisement.setEmploymentType(new EmploymentType());
            AdvertisementDTO advertisementDTO = AdvertisementFactory.createAdvertisementDTO(advertisement);
            advertisements.add(advertisement);
            advertisementDTOS.add(advertisementDTO);
            Mockito.when(advertisementRepository.findByWorkDescriptionContainingIgnoreCaseOrTitleContainingIgnoreCase("test", "test")).thenReturn(advertisements);
            assertEquals(advertisementDTOS,searchControl.searchResults("test", "test"));
        } catch (EmptySearchException e) {
            fail();
        }
    }

    @DisplayName("searchResults returns list of AdvertisementDTOs when results are found by Loaction")
    @Test
    void testSearchAdvertisementByLocation() {
        try {
            List<Advertisement> advertisements = new LinkedList<>();
            List<AdvertisementDTO> advertisementDTOS = new ArrayList<>();
            Advertisement advertisement = new Advertisement();
            advertisement.setAdvertisementCategory(new AdvertisementCategory());
            advertisement.setContact(new Contact());
            advertisement.setEmploymentType(new EmploymentType());
            AdvertisementDTO advertisementDTO = AdvertisementFactory.createAdvertisementDTO(advertisement);
            advertisements.add(advertisement);
            advertisementDTOS.add(advertisementDTO);
            Mockito.when(advertisementRepository.findAdvertisementsByAddress_TownIgnoreCase("test")).thenReturn(advertisements);
            assertEquals(advertisementDTOS,searchControl.searchResults("test", "test"));
        } catch (EmptySearchException e) {
            fail();
        }
    }

    @DisplayName("searchResults returns list of AdvertisementDTOs without duplicates when results are found by both Term and Location")
    @Test
    void testDuplicate() {
        try {
            List<Advertisement> advertisements = new LinkedList<>();
            List<AdvertisementDTO> advertisementDTOS = new ArrayList<>();
            Advertisement advertisement = new Advertisement();
            advertisement.setAdvertisementCategory(new AdvertisementCategory());
            advertisement.setContact(new Contact());
            advertisement.setEmploymentType(new EmploymentType());
            AdvertisementDTO advertisementDTO = AdvertisementFactory.createAdvertisementDTO(advertisement);
            advertisements.add(advertisement);
            advertisementDTOS.add(advertisementDTO);
            Mockito.when(advertisementRepository.findByWorkDescriptionContainingIgnoreCaseOrTitleContainingIgnoreCase("test", "test")).thenReturn(advertisements);
            Mockito.when(advertisementRepository.findAdvertisementsByAddress_TownIgnoreCase("test")).thenReturn(advertisements);
            assertEquals(advertisementDTOS,searchControl.searchResults("test", "test"));
        } catch (EmptySearchException e) {
            fail();
        }
    }
}