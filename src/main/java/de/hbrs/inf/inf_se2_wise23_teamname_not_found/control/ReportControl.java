package de.hbrs.inf.inf_se2_wise23_teamname_not_found.control;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Report;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.User;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.ReportRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.UserRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.ReportError;

import lombok.AllArgsConstructor;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

@AllArgsConstructor
public class ReportControl {

    private final UserRepository userRepository;
    private final ReportRepository reportRepository;

    public Set<ReportError> report(User reportee, User reporter) {
        Set<ReportError> errors = EnumSet.noneOf(ReportError.class);
        //Map Timestamp to check if time passed between reports
        List<LocalDateTime> reports = this.reportRepository.findReportsByReporteeAndAndReporter(reportee.getUserId(), reporter.getUserId())
                .stream().map(Report::getTimeStamp).sorted().toList();

        //Cooldown of min 1 Day
        if(!reports.isEmpty()) {
            if(Duration.between(reports.get(reports.size() - 1), LocalDateTime.now()).toMillis() < TimeUnit.SECONDS.toMillis(5)) {
                errors.add(ReportError.ALREADY_REPORTED);
            }
        }

        if(!errors.isEmpty()) {
            return errors;
        }

        //Create Report Object
        Report report = new Report(null, reportee, reporter, LocalDateTime.now());
        //Save Report Object to Database
        this.reportRepository.save(report);

        //Check if sum of new Reports is 3 or greater
        if(reports.size() >= 2) {
            reportee.setDeprecated(true);
            this.userRepository.save(reportee);
        }

        return errors;
    }
}
