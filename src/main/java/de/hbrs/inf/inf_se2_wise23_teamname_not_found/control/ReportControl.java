package de.hbrs.inf.inf_se2_wise23_teamname_not_found.control;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.CompanyDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.StudentDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Report;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.User;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.CompanyRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.ReportRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.UserRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.ReportError;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

@Component
@AllArgsConstructor
public class ReportControl {

    private final UserRepository userRepository;
    private final ReportRepository reportRepository;
    private final CompanyRepository companyRepository;

    public Set<ReportError> report(User reportee, User reporter) {
        Set<ReportError> errors = EnumSet.noneOf(ReportError.class);
        //Map Timestamp to check if time passed between reports
        List<LocalDateTime> reports = this.reportRepository.findReportsByReportee_UserIdAndReporter_UserId(reportee.getUserId(), reporter.getUserId())
                .stream().map(Report::getTimeStamp).sorted().toList();

        //Cooldown of min 1 Day
        if(!reports.isEmpty()) {
            if(Duration.between(reports.get(reports.size() - 1), LocalDateTime.now()).toMillis() < TimeUnit.SECONDS.toMillis(5)) {
                errors.add(ReportError.ALREADY_REPORTED);
            }
        }

        if(reportee.getDeprecated()) {
            errors.add(ReportError.USER_ALREADY_DEPRECATED);
        }

        if(!errors.isEmpty()) {
            System.out.println("Errors");
            return errors;
        }

        //Create Report Object
        Report report = new Report(null, reportee, reporter, LocalDateTime.now());
        //Save Report Object to Database
        this.reportRepository.save(report);
        System.out.println("Save");

        //Check if sum of new Reports is 3 or greater
        if(reports.size() >= 2) {
            System.out.println("Deprecate");
            reportee.setDeprecated(true);
            this.userRepository.save(reportee);
        }

        return errors;
    }

    public Set<ReportError> report(CompanyDTO companyDTO, StudentDTO studentDTO) {
        Set<ReportError> errors = EnumSet.noneOf(ReportError.class);
        if(!this.companyRepository.existsByCompanyId(companyDTO.getCompanyID())) {
            errors.add(ReportError.COMPANY_UUID_NOT_FOUND);
        }

        if(!this.userRepository.existsById(studentDTO.getUserId())) {
            errors.add(ReportError.USER_UUID_NOT_FOUND);
        }

        if(!errors.isEmpty()) {
            return errors;
        }

        return this.report(this.companyRepository.findCompanyByCompanyId(companyDTO.getCompanyID()).getUser(), this.userRepository.findUserByUserId(studentDTO.getUserId()));
    }
}
