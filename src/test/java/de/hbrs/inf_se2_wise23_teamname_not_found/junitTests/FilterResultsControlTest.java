package de.hbrs.inf_se2_wise23_teamname_not_found.junitTests;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.FilterResultsControl;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.AdvertisementCategoryListIsEmptyException;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.AdvertisementListIsEmptyException;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.SalaryIsNullException;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.WorkHoursIsNullException;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.AdvertisementCategoryDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.AdvertisementDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.LinkedList;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class FilterResultsControlTest {

    private FilterResultsControl filterResultsControl;
    private List<AdvertisementDTO> unfilteredAdvertisementDTOS;
    private List<AdvertisementDTO> filteredAdvertisementDTOS;
    private AdvertisementDTO advertisementDTO1;
    private AdvertisementDTO advertisementDTO2;
    private AdvertisementDTO advertisementDTO3;
    private AdvertisementDTO advertisementDTO4;

    @BeforeEach
    void setUp() {
        filterResultsControl = new FilterResultsControl();
        unfilteredAdvertisementDTOS = new LinkedList<>();
        filteredAdvertisementDTOS = new LinkedList<>();
        advertisementDTO1 = new AdvertisementDTO();
        advertisementDTO2 = new AdvertisementDTO();
        advertisementDTO3 = new AdvertisementDTO();
        advertisementDTO4 = new AdvertisementDTO();
        unfilteredAdvertisementDTOS.add(advertisementDTO1);
        unfilteredAdvertisementDTOS.add(advertisementDTO2);
        unfilteredAdvertisementDTOS.add(advertisementDTO3);
        unfilteredAdvertisementDTOS.add(advertisementDTO4);
    }

    @DisplayName("filterByCategory throws exceptions correctly")
    @Test
    void testFilterByCategoryThrowsException() {
        assertThrows(AdvertisementListIsEmptyException.class, () -> filterResultsControl.filterByCategory(new LinkedList<>(), new LinkedList<>()));
        assertThrows(AdvertisementCategoryListIsEmptyException.class, () -> filterResultsControl.filterByCategory(unfilteredAdvertisementDTOS, new LinkedList<>()));
    }

    @DisplayName("filterByCategory filters the given list by category and returns filtered list when given unfiltered list")
    @Test
    void testFilterByCategory() {
        List<AdvertisementCategoryDTO> advertisementCategoryDTOList = new LinkedList<>();
        AdvertisementCategoryDTO advertisementCategoryDTO1 = new AdvertisementCategoryDTO(new UUID(12,12),1);
        AdvertisementCategoryDTO advertisementCategoryDTO2 = new AdvertisementCategoryDTO(new UUID(11,11),2);
        AdvertisementCategoryDTO advertisementCategoryDTO3 = new AdvertisementCategoryDTO(new UUID(10,10),3);
        advertisementCategoryDTOList.add(advertisementCategoryDTO1);
        advertisementCategoryDTOList.add(advertisementCategoryDTO2);
        advertisementDTO1.setAdvertisementCategory(advertisementCategoryDTO1);
        advertisementDTO2.setAdvertisementCategory(advertisementCategoryDTO2);
        advertisementDTO3.setAdvertisementCategory(advertisementCategoryDTO3);
        advertisementDTO4.setAdvertisementCategory(advertisementCategoryDTO3);
        filteredAdvertisementDTOS.add(advertisementDTO1);
        filteredAdvertisementDTOS.add(advertisementDTO2);
        try {
            assertEquals(filteredAdvertisementDTOS, filterResultsControl.filterByCategory(unfilteredAdvertisementDTOS, advertisementCategoryDTOList));
        } catch (AdvertisementListIsEmptyException | AdvertisementCategoryListIsEmptyException e) {
            fail();
        }
    }

    @DisplayName("filterBySalary throws exceptions correctly")
    @Test
    void testFilterBySalaryThrowsException() {
        assertThrows(AdvertisementListIsEmptyException.class, () -> filterResultsControl.filterBySalary(new LinkedList<>(), 1000.0));
        assertThrows(SalaryIsNullException.class, () -> filterResultsControl.filterBySalary(unfilteredAdvertisementDTOS, null));
    }

    @DisplayName("filterBySalary filters the given list by salary and returns filtered list when given unfiltered list")
    @Test
    void testFilterBySalary() {
        advertisementDTO1.setMinSalary(1000.0);
        advertisementDTO2.setMinSalary(2000.0);
        advertisementDTO3.setMinSalary(3000.0);
        advertisementDTO4.setMinSalary(4000.0);
        filteredAdvertisementDTOS.add(advertisementDTO3);
        filteredAdvertisementDTOS.add(advertisementDTO4);
        try {
            assertEquals(filteredAdvertisementDTOS, filterResultsControl.filterBySalary(unfilteredAdvertisementDTOS, 3000.0));
        } catch (AdvertisementListIsEmptyException | SalaryIsNullException e) {
            fail();
        }
    }

    @DisplayName("filterByWorkHours throws exceptions correctly")
    @Test
    void testFilterByWorkHoursThrowsException() {
        assertThrows(AdvertisementListIsEmptyException.class, () -> filterResultsControl.filterByWorkHours(new LinkedList<>(), "Vollzeit"));
        assertThrows(WorkHoursIsNullException.class, () -> filterResultsControl.filterByWorkHours(unfilteredAdvertisementDTOS, null));
    }

    @DisplayName("filterByWorkHours filters the given list by workHours and returns filtered list when given unfiltered list")
    @Test
    void testFilterByWorkHours() {
        advertisementDTO1.setWorkHours("Vollzeit");
        advertisementDTO2.setWorkHours("Vollzeit");
        advertisementDTO3.setWorkHours("Teilzeit");
        advertisementDTO4.setWorkHours("Teilzeit");
        filteredAdvertisementDTOS.add(advertisementDTO1);
        filteredAdvertisementDTOS.add(advertisementDTO2);
        try {
            assertEquals(filteredAdvertisementDTOS, filterResultsControl.filterByWorkHours(unfilteredAdvertisementDTOS, "Vollzeit"));
        } catch (Exception e){
            fail();
        }
    }




}
