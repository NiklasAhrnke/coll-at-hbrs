package de.hbrs.inf_se2_wise23_teamname_not_found.junitTests;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.SearchControl;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.EmptySearchException;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.*;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.*;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.factories.AdvertisementFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.*;

import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;


import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class SearchControlTests {

    @Mock
    private AdvertisementRepository advertisementRepository;

    @InjectMocks
    private SearchControl searchControl;

    private List<Advertisement> advertisements;
    List<AdvertisementDTO> advertisementDTOS;
    Advertisement advertisement;

    @BeforeEach
    void setup(){
        advertisements = new LinkedList<>();
        advertisementDTOS = new ArrayList<>();
        advertisement = new Advertisement(new UUID(12,12), "test", new AdvertisementCategory(), LocalDate.now(), LocalDate.now(), new Contact(), new Address(), new Company(
                new UUID(12,12), "test", "test", "test", "test", "test", "test", "test", "test", 1.0,1, new User()
        ), "test", "test", "test", "test", 1.0, 1.0, new EmploymentType());
        AdvertisementDTO advertisementDTO = AdvertisementFactory.createAdvertisementDTO(advertisement);
        advertisements.add(advertisement);
        advertisementDTOS.add(advertisementDTO);

    }
    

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
            Mockito.when(advertisementRepository.findByWorkDescriptionContainingIgnoreCaseOrTitleContainingIgnoreCase("test", "test")).thenReturn(advertisements);
            assertEquals(advertisementDTOS,searchControl.searchResults("test", "test"));
        } catch (EmptySearchException e) {
            fail();
        }
    }

    @DisplayName("searchResults returns list of AdvertisementDTOs when results are found by Location")
    @Test
    void testSearchAdvertisementByLocation() {
        try {
            Mockito.when(advertisementRepository.findByAddressTownContainingIgnoreCase("test")).thenReturn(advertisements);
            assertEquals(advertisementDTOS,searchControl.searchResults("test", "test"));
        } catch (EmptySearchException e) {
            fail();
        }
    }

    @DisplayName("searchResults returns list of AdvertisementDTOs without duplicates when results are found by both Term and Location")
    @Test
    void testDuplicate() {
        try {
            Mockito.when(advertisementRepository.findByWorkDescriptionContainingIgnoreCaseOrTitleContainingIgnoreCase("test", "test")).thenReturn(advertisements);
            Mockito.when(advertisementRepository.findByAddressTownContainingIgnoreCase("test")).thenReturn(advertisements);
            assertEquals(advertisementDTOS,searchControl.searchResults("test", "test"));
        } catch (EmptySearchException e) {
            fail();
        }
    }
}