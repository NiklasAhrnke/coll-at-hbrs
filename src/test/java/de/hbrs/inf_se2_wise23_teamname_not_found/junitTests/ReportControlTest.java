package de.hbrs.inf_se2_wise23_teamname_not_found.junitTests;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.ReportControl;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Report;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.User;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.ReportRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.ReportError;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.*;

import java.time.LocalDateTime;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;

public class ReportControlTest {

    @Spy
    private ReportRepository reportRepository;

    @InjectMocks
    private ReportControl reportControl;

    private User reportee;
    private User reporter;

    @BeforeEach
    public void setup() {
        reportee = new User(new UUID(12, 12), "reportee", "password", "description", null, false, null, null);
        reporter = new User(new UUID(12, 12), "reporter", "password", "description", null, false, null, null);
        MockitoAnnotations.openMocks(this);
    }

    @Test
    @DisplayName("ReportControl report returns empty error set if no reports exist")
    public void testReportEmptyReportList() {
        Set<ReportError> errors = EnumSet.noneOf(ReportError.class);
        assertEquals(errors, reportControl.report(reportee, reporter));
    }

    @Test
    @DisplayName("ReportControl report returns empty error set if time between reports is greater then 1 day")
    public void testReportEmptyReportListTime() {
        List<Report> reports = List.of(new Report(null, reportee, reporter, LocalDateTime.now().minusDays(1)));
        Mockito.when(reportRepository.findReportsByReportee_UserIdAndReporter_UserId(reportee.getUserId(), reporter.getUserId())).thenReturn(reports);
        Set<ReportError> errors = EnumSet.noneOf(ReportError.class);
        assertEquals(errors, reportControl.report(reportee, reporter));
    }

    @Test
    @DisplayName("ReportControl report returns error set containing ALREADY_REPORTED if time between reports is less than 1 day")
    public void testReportAlreadyReported() {
        List<Report> reports = List.of(new Report(null, reportee, reporter, LocalDateTime.now()));
        Mockito.when(reportRepository.findReportsByReportee_UserIdAndReporter_UserId(reportee.getUserId(), reporter.getUserId())).thenReturn(reports);
        Set<ReportError> errors = EnumSet.noneOf(ReportError.class);
        errors.add(ReportError.ALREADY_REPORTED);
        assertEquals(errors, reportControl.report(reportee, reporter));
    }

    @Test
    @DisplayName("ReportControl calls save method of reportRepository exactly one time if no errors occur")
    public void testReportCallsSave() {
        Set<ReportError> errors = EnumSet.noneOf(ReportError.class);
        assertEquals(errors, reportControl.report(reportee, reporter));
        verify(reportRepository, Mockito.times(1)).save(ArgumentMatchers.any(Report.class));

    }
}
