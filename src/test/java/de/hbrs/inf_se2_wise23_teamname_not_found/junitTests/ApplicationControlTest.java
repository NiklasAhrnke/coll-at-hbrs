package de.hbrs.inf_se2_wise23_teamname_not_found.junitTests;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.ApplicationControl;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.StudentDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Student;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.AdvertisementRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.ApplicationRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.CurriculumVitaeRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.StudentRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.ApplicationError;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.Spy;

import java.util.EnumSet;
import java.util.Set;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.MockitoAnnotations.openMocks;

public class ApplicationControlTest {

    @Mock
    private AdvertisementRepository advertisementRepository;
    @Spy
    private ApplicationRepository applicationRepository;
    @Mock
    private CurriculumVitaeRepository curriculumVitaeRepository;
    @Mock
    private StudentRepository studentRepository;


    private ApplicationControl applicationControl;

    @BeforeEach
    public void setUp() {
        openMocks(this);
        this.applicationControl = new ApplicationControl(advertisementRepository, applicationRepository, curriculumVitaeRepository, studentRepository);
    }

    @DisplayName("Test apply method with no UUID returns INVALID_ADVERTISEMENT_ID error")
    @Test
    public void testApplyIDErrors() {
        Set<ApplicationError> errors = EnumSet.noneOf(ApplicationError.class);
        errors.add(ApplicationError.INVALID_ADVERTISEMENT_ID);
        assertEquals(errors ,applicationControl.apply(new StudentDTO(), null, null, null, null));
    }

    @DisplayName("Test apply method with invalid UUID returns Advertisement_Does_Not_Exist, Already_Applied, Subject_IS_EMPTY and DESCRIPTION_IS_EMPTY errors correctly")
    @Test
    public void testApplyErrors() {
        Mockito.when(applicationRepository.existsByAdvertisement_AdvertisementIdAndStudent_StudentId(Mockito.any(), Mockito.any())).thenReturn(true);
        Set<ApplicationError> errors = EnumSet.noneOf(ApplicationError.class);
        errors.add(ApplicationError.Advertisement_Does_Not_Exist);
        errors.add(ApplicationError.Already_Applied);
        errors.add(ApplicationError.Subject_IS_EMPTY);
        errors.add(ApplicationError.DESCRIPTION_IS_EMPTY);
        assertEquals(errors ,applicationControl.apply(new StudentDTO(), UUID.randomUUID().toString(), null, null, null));
    }

    @DisplayName("Test apply method with no CV returns No_cV_found error")
    @Test
    public void testApplyNoCVError() {
        Mockito.when(applicationRepository.existsByAdvertisement_AdvertisementIdAndStudent_StudentId(Mockito.any(), Mockito.any())).thenReturn(false);
        Mockito.when(advertisementRepository.existsByAdvertisementId(Mockito.any())).thenReturn(true);
        Mockito.when(studentRepository.findStudentByUser_UserId(Mockito.any())).thenReturn(new Student());
        Set<ApplicationError> errors = EnumSet.noneOf(ApplicationError.class);
        errors.add(ApplicationError.No_cV_found);
        assertEquals(errors ,applicationControl.apply(new StudentDTO(), UUID.randomUUID().toString(), "test", "test", null));

    }

    @DisplayName("Test apply method with no errors creates new cv if it does not exist already")
    @Test
    public void testApplyNoErrorsNoDuplicateCv() {
        Mockito.when(applicationRepository.existsByAdvertisement_AdvertisementIdAndStudent_StudentId(Mockito.any(), Mockito.any())).thenReturn(false);
        Mockito.when(advertisementRepository.existsByAdvertisementId(Mockito.any())).thenReturn(true);
        Mockito.when(studentRepository.findStudentByUser_UserId(Mockito.any())).thenReturn(new Student());
        Mockito.when(curriculumVitaeRepository.existsByHash(Mockito.any())).thenReturn(false);
        assertEquals(EnumSet.noneOf(ApplicationError.class) ,applicationControl.apply(new StudentDTO(), UUID.randomUUID().toString(), "test", "test", new byte[0]));
        verify(curriculumVitaeRepository, times(1)).save(Mockito.any());
    }

    @DisplayName("Test apply method with no errors uses already existing cv to avoid duplicate entries")
    @Test
    public void testApplyNoErrorsDuplicateCv() {
        Mockito.when(applicationRepository.existsByAdvertisement_AdvertisementIdAndStudent_StudentId(Mockito.any(), Mockito.any())).thenReturn(false);
        Mockito.when(advertisementRepository.existsByAdvertisementId(Mockito.any())).thenReturn(true);
        Mockito.when(studentRepository.findStudentByUser_UserId(Mockito.any())).thenReturn(new Student());
        Mockito.when(curriculumVitaeRepository.existsByHash(Mockito.any())).thenReturn(true);
        assertEquals(EnumSet.noneOf(ApplicationError.class) ,applicationControl.apply(new StudentDTO(), UUID.randomUUID().toString(), "test", "test", new byte[0]));
        verify(curriculumVitaeRepository, times(1)).findCurriculumVitaeByHash(Mockito.any());
    }

    @DisplayName("Test apply method with no errors saves application")
    @Test
    public void testApplyNoErrorsSavesApplication() {
        Mockito.when(applicationRepository.existsByAdvertisement_AdvertisementIdAndStudent_StudentId(Mockito.any(), Mockito.any())).thenReturn(false);
        Mockito.when(advertisementRepository.existsByAdvertisementId(Mockito.any())).thenReturn(true);
        Mockito.when(studentRepository.findStudentByUser_UserId(Mockito.any())).thenReturn(new Student());
        Mockito.when(curriculumVitaeRepository.existsByHash(Mockito.any())).thenReturn(true);
        assertEquals(EnumSet.noneOf(ApplicationError.class) ,applicationControl.apply(new StudentDTO(), UUID.randomUUID().toString(), "test", "test", new byte[0]));
        verify(applicationRepository, times(1)).save(Mockito.any());
    }




}
