package de.hbrs.inf_se2_wise23_teamname_not_found.it;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.InfSe2Wise23TeamnameNotFoundApplication;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.*;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.UUID;


@SpringBootTest(
        classes = InfSe2Wise23TeamnameNotFoundApplication.class,
        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT,
        properties = {
                "spring.jpa.properties.hibernate.default_schema=test_dbs_se2",
                "spring.jpa.hibernate.ddl-auto=create"
        }
)
@SuppressWarnings("unused")
public abstract class ITEntitiesRepository {
    @Autowired
    private AddressRepository addressRepository;

    @Autowired
    private AdvertisementRepository advertisementRepository;

    @Autowired
    private ApplicationRepository applicationRepository;

    @Autowired
    private CompanyRepository companyRepository;

    @Autowired
    private ContactRepository contactRepository;

    @Autowired
    private CurriculumVitaeRepository curriculumVitaeRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private UserRepository userRepository;

    @Test
    public void testAddressRepository() {
        Address address = new Address();
        address.setAddressId(UUID.randomUUID());
        address.setStreet("Main Street");
        address.setHouseNumber("123");
        address.setPostalCode("54321");
        address.setTown("Example Town");

        Address savedAddress = addressRepository.save(address);

        assertNotNull(savedAddress);
        assertNotNull(savedAddress.getAddressId());
        assertEquals("Main Street", savedAddress.getStreet());
    }

    @Test
    public void testCurriculumVitaeRepository() {
        UUID curriculumVitaeId = UUID.randomUUID();

        CurriculumVitae curriculumVitae = new CurriculumVitae();
        curriculumVitae.setCurriculumVitaeId(curriculumVitaeId);
        curriculumVitae.setHash("hash123");
        curriculumVitae.setCurriculumVitaeData(new byte[]{1, 2, 3, 4}); // Example data for byte array

        CurriculumVitae savedCurriculumVitae = curriculumVitaeRepository.save(curriculumVitae);

        assertNotNull(savedCurriculumVitae);
        assertEquals(curriculumVitaeId, savedCurriculumVitae.getCurriculumVitaeId());
        assertEquals("hash123", savedCurriculumVitae.getHash());
        assertArrayEquals(new byte[]{1, 2, 3, 4}, savedCurriculumVitae.getCurriculumVitaeData());
    }

    @Test
    public void testUserRepository() {
        Contact contact = new Contact();
        contact.setContactId(UUID.randomUUID());
        contact.setEmail("test@example.com");
        contact.setPhone_number("123456789");

        Address address = new Address();
        address.setAddressId(UUID.randomUUID());
        address.setStreet("Domkloster");
        address.setHouseNumber("4");
        address.setPostalCode("50667");
        address.setTown("Köln");

        UUID userId = UUID.fromString("11111111-2222-3333-4444-555555555555");
        User user = new User();
        user.setUserId(userId);
        user.setUsername("John Doe");
        user.setPassword("test_password");
        user.setDescription("Test description");
        user.setPicture(new byte[]{0, 1, 0, 1});
        user.setDeprecated(false);
        user.setContact(contact);
        user.setAddress(address);

        User savedUser = userRepository.save(user);

        User retrievedUser = userRepository.findById(savedUser.getUserId()).orElse(null);

        assertNotNull(retrievedUser);
        assertNotNull(retrievedUser.getUserId());
        assertEquals("John Doe", retrievedUser.getUsername());
        assertEquals("Test description", retrievedUser.getDescription());
        assertArrayEquals(new byte[]{0, 1, 0, 1}, retrievedUser.getPicture());
        assertFalse(retrievedUser.getDeprecated());
        assertNotNull(retrievedUser.getContact());
        assertNotNull(retrievedUser.getAddress());
        assertEquals("test@example.com", retrievedUser.getContact().getEmail());
        assertEquals("Domkloster", retrievedUser.getAddress().getStreet());
    }

    @Test
    public void testStudentRepository() {
        Contact contact = new Contact();
        contact.setContactId(UUID.randomUUID());
        contact.setEmail("test@example.com");
        contact.setPhone_number("123456789");

        Address address = new Address();
        address.setAddressId(UUID.randomUUID());
        address.setStreet("Domkloster");
        address.setHouseNumber("4");
        address.setPostalCode("50667");
        address.setTown("Köln");

        UUID userId = UUID.fromString("11111111-2222-3333-4444-555555555555");
        User user = new User();
        user.setUserId(userId);
        user.setUsername("John Doe");
        user.setPassword("test_password");
        user.setDescription("Test description");
        user.setPicture(new byte[]{0, 1, 0, 1});
        user.setDeprecated(false);
        user.setContact(contact);
        user.setAddress(address);

        User savedUser = userRepository.save(user);

        CurriculumVitae curriculumVitae = new CurriculumVitae();
        curriculumVitae.setCurriculumVitaeId(UUID.randomUUID());
        curriculumVitae.setHash("hash123");
        curriculumVitae.setCurriculumVitaeData(new byte[]{1, 2, 3, 4});

        CurriculumVitae savedCurriculumVitae = curriculumVitaeRepository.save(curriculumVitae);

        Student student = new Student();
        student.setStudentId(UUID.randomUUID());
        student.setFirstName("John");
        student.setLastName("Doe");
        student.setDegreeProgram("Computer Science");
        student.setDateOfBirth(LocalDate.of(2000, 5, 15));
        student.setRegistrationNumber(123456);

        student.setCurriculumVitae(curriculumVitae);
        student.setUser(user);

        Student savedStudent = studentRepository.save(student);

        assertNotNull(savedStudent);

        assertEquals("John", savedStudent.getFirstName());
        assertEquals("Doe", savedStudent.getLastName());
        assertEquals("Computer Science", savedStudent.getDegreeProgram());
        assertEquals(LocalDate.of(2000, 5, 15), savedStudent.getDateOfBirth());
        assertEquals(123456, savedStudent.getRegistrationNumber());
        assertNotNull(savedStudent.getUser());
        assertNotNull(savedStudent.getCurriculumVitae());
    }


}
