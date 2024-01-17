package de.hbrs.inf_se2_wise23_teamname_not_found.junitTests;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.SortResultsControl;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.AdvertisementDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.LinkedList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SortResultsControlTest {

    private SortResultsControl sortResultsControl;
    private List<AdvertisementDTO> unsortedAdvertisementDTOS;
    private List<AdvertisementDTO> sortedAdvertisementDTOS;
    private AdvertisementDTO advertisementDTO1;
    private AdvertisementDTO advertisementDTO2;
    private AdvertisementDTO advertisementDTO3;
    private AdvertisementDTO advertisementDTO4;


    @BeforeEach
    void setup(){
        sortResultsControl = new SortResultsControl();
        unsortedAdvertisementDTOS = new LinkedList<>();
        sortedAdvertisementDTOS = new LinkedList<>();
        advertisementDTO1 = new AdvertisementDTO();
        advertisementDTO2 = new AdvertisementDTO();
        advertisementDTO3 = new AdvertisementDTO();
        advertisementDTO4 = new AdvertisementDTO();
        unsortedAdvertisementDTOS.add(advertisementDTO1);
        unsortedAdvertisementDTOS.add(advertisementDTO2);
        unsortedAdvertisementDTOS.add(advertisementDTO3);
        unsortedAdvertisementDTOS.add(advertisementDTO4);
    }

    @DisplayName("sortByAlphabeticalOrder sorts the given list by alphabetical order and returns sorted list when given sorted list")
    @Test
    void testSortByCreationDate(){
        advertisementDTO1.setCreationDate(LocalDate.now());
        advertisementDTO2.setCreationDate(LocalDate.now().minus(1, ChronoUnit.SECONDS));
        advertisementDTO3.setCreationDate(LocalDate.now().minus(2,ChronoUnit.SECONDS));
        advertisementDTO4.setCreationDate(LocalDate.now().plus(1,ChronoUnit.SECONDS));
        sortedAdvertisementDTOS.add(advertisementDTO4);
        sortedAdvertisementDTOS.add(advertisementDTO1);
        sortedAdvertisementDTOS.add(advertisementDTO2);
        sortedAdvertisementDTOS.add(advertisementDTO3);
        assertEquals(sortedAdvertisementDTOS, sortResultsControl.sortByCreationDate(unsortedAdvertisementDTOS));
        assertEquals(sortedAdvertisementDTOS, sortResultsControl.sortByCreationDate(sortedAdvertisementDTOS));
    }

    @DisplayName("sortByAlphabeticalOrder sorts the given list by alphabetical order and returns sorted list when given sorted list")
    @Test
    void testSortBySalary(){
        advertisementDTO1.setMinSalary(1000.0);
        advertisementDTO2.setMinSalary(2000.0);
        advertisementDTO3.setMinSalary(3000.0);
        advertisementDTO4.setMinSalary(4000.0);
        sortedAdvertisementDTOS.add(advertisementDTO4);
        sortedAdvertisementDTOS.add(advertisementDTO3);
        sortedAdvertisementDTOS.add(advertisementDTO2);
        sortedAdvertisementDTOS.add(advertisementDTO1);
        assertEquals(sortedAdvertisementDTOS, sortResultsControl.sortBySalary(unsortedAdvertisementDTOS));
    }

    @DisplayName("sortByAlphabeticalOrder sorts the given list by alphabetical order and returns sorted list when given sorted list")
    @Test
    void testSortByAlphabeticalOrder(){
        advertisementDTO1.setTitle("d");
        advertisementDTO2.setTitle("c");
        advertisementDTO3.setTitle("b");
        advertisementDTO4.setTitle("a");
        sortedAdvertisementDTOS.add(advertisementDTO4);
        sortedAdvertisementDTOS.add(advertisementDTO3);
        sortedAdvertisementDTOS.add(advertisementDTO2);
        sortedAdvertisementDTOS.add(advertisementDTO1);
        assertEquals(sortedAdvertisementDTOS, SortResultsControl.sortByAlphabethicalOrder(unsortedAdvertisementDTOS));
        assertEquals(sortedAdvertisementDTOS, SortResultsControl.sortByAlphabethicalOrder(sortedAdvertisementDTOS));
    }


}
