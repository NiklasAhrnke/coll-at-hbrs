package de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Report;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
public interface ReportRepository extends JpaRepository<Report, UUID> {

    List<Report> findReportsByReportee_UserIdAndReporter_UserId(UUID reportee, UUID reporter);
}
