package de.hbrs.inf_se2_wise23_teamname_not_found.junitTests;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.AdvertisementControl;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.AdvertisementCategory;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.EmploymentType;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.AdvertisementCategoryRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.CompanyRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.EmploymentTypeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import java.util.LinkedList;
import java.util.List;
import java.util.UUID;

import static com.helger.commons.mock.CommonsAssert.assertEquals;
import static org.mockito.Mockito.when;

public class AdvertismentControlTest {
    @Mock
    private AdvertisementCategoryRepository advertisementCategoryRepository;
    @Mock
    private EmploymentTypeRepository employmentTypeRepository;
    @Mock
    private CompanyRepository companyRepository;
    @InjectMocks
    private AdvertisementControl advertisementControl;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
    }

    @DisplayName("AdvertisementControl getALL returns all categories")
    @Test
    public void testGetAll(){
        List<AdvertisementCategory> list = new LinkedList<>();
        Mockito.when(advertisementCategoryRepository.findAll()).thenReturn(list);
        assertEquals(list, advertisementControl.getAll());
    }

    @DisplayName("AdvertisementControl getNameList returns all names")
    @Test
    public void testGetNameList(){
        List<String> nameList = new LinkedList<>();
        nameList.add("name");
        LinkedList<AdvertisementCategory> categoryList = new LinkedList<>();
        categoryList.add(new AdvertisementCategory(new UUID(12, 12), "name"));
        Mockito.when(advertisementCategoryRepository.findAll()).thenReturn(categoryList);
        assertEquals(nameList, advertisementControl.getNameList());
    }

    @DisplayName("AdvertisementControl getEmployment returns all employment types")
    @Test
    public void testGetEmployment(){
        List<EmploymentType> employmentList = new LinkedList<>();
        EmploymentType testEmployment = new EmploymentType();
        testEmployment.setName("test");
        employmentList.add(testEmployment);
        List<String> employmentNameList = new LinkedList<>();
        employmentNameList.add("test");
        Mockito.when(employmentTypeRepository.findAll()).thenReturn(employmentList);
        assertEquals(employmentNameList, advertisementControl.getEmployment());
    }


}
