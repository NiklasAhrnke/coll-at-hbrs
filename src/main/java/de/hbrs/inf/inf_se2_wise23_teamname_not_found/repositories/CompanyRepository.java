package de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Company;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public interface CompanyRepository extends JpaRepository<Company, UUID> {
    Company findCompanyByCompanyId(UUID companyId);

    boolean existsByUserUserId(UUID userId);
    boolean existsByCompanyId(UUID companyId);

    Company findCompanyByUser(User user);
}
