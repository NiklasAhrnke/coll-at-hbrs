package de.hbrs.inf_se2_wise23_teamname_not_found.junitTests;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.SearchControl;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.EmptySearchException;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.*;

import java.util.ArrayList;


import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
public class SearchControlTests {

    @Mock
    private AdvertisementRepository advertisementRepository;

    @InjectMocks
    private SearchControl searchControl;

    @BeforeEach
    void setup() {
        SearchControl searchControl = new SearchControl();
    }

    @DisplayName("searchResults throws EmptySearchException when searchTerm is null or empty")
    @Test
    void testSearchResultsThrowException() {
        assertThrows(EmptySearchException.class, () -> searchControl.searchResults(null, null));
        assertThrows(EmptySearchException.class, () -> searchControl.searchResults("", null));
        assertThrows(EmptySearchException.class, () -> searchControl.searchResults(null, ""));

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
}