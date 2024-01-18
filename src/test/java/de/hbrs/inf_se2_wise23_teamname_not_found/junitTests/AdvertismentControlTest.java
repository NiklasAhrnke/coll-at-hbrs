package de.hbrs.inf_se2_wise23_teamname_not_found.junitTests;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.AdvertisementControl;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.*;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.CompanyDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.*;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.AdvertisementCategoryRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.AdvertisementRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.CompanyRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.EmploymentTypeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;

import static com.helger.commons.mock.CommonsAssert.assertEquals;
import static org.mockito.Mockito.verify;

public class AdvertismentControlTest {
    @Mock
    private AdvertisementCategoryRepository advertisementCategoryRepository;
    @Mock
    private EmploymentTypeRepository employmentTypeRepository;
    @Mock
    private CompanyRepository companyRepository;
    @Spy
    private AdvertisementRepository advertisementRepository;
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
        List<Long> nameList = new LinkedList<>();
        nameList.add((long)1);
        LinkedList<AdvertisementCategory> categoryList = new LinkedList<>();
        categoryList.add(new AdvertisementCategory(new UUID(12, 12),
                1));
        Mockito.when(advertisementCategoryRepository.findAll()).thenReturn(categoryList);
        assertEquals(nameList, advertisementControl.getNameList());
    }

    @DisplayName("AdvertisementControl getEmployment returns all employment types")
    @Test
    public void testGetEmployment(){
        List<EmploymentType> employmentList = new LinkedList<>();
        EmploymentType testEmployment = new EmploymentType();
        testEmployment.setName(-3);
        employmentList.add(testEmployment);
        List<String> employmentNameList = new LinkedList<>();
        employmentNameList.add("test");
        Mockito.when(employmentTypeRepository.findAll()).thenReturn(employmentList);

    }

    @DisplayName("AdvertisementControl createAdvertisement creates an advertisement correctly")
    @Test
    public void testCreateAdvertisement() throws MaxSalaryInvalidException, DescriptionInvalidException, StartOffDateInvalidException, TitleInvalidException, QualificationsInvalidException, AdvertisementCategoryInvalidException, MinSalarayInvalidException, EmploymentTypeInvalidException, WorkHoursInvalidException {
        AdvertisementCategory advertisementCategory = new AdvertisementCategory(new UUID(12, 12), 1);
        EmploymentType employmentType = new EmploymentType();
        CompanyDTO company = new CompanyDTO();
        Company company1 = new Company( new UUID(12, 12), "test", "test", "test","test", "test", "test", "test", "test", (double)1, 1, new User());
        Mockito.when(advertisementCategoryRepository.findAdvertisementCategoriesByName(1)).thenReturn(advertisementCategory);
        Mockito.when(companyRepository.findCompanyByCompanyId(company.getCompanyID())).thenReturn(company1);
        advertisementControl.createAdvertisement(company, new UUID(12, 12), 1, "test", LocalDate.now(), LocalDate.now(), "test", "test", "test", "test", 1d, 1d, 1);
        verify(advertisementRepository, Mockito.times(1)).save(ArgumentMatchers.any(Advertisement.class));
    }


}
