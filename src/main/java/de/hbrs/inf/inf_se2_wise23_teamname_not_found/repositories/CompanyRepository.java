package de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.CompanyDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Company;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public interface CompanyRepository extends JpaRepository<Company, UUID> {
    void saveCompany(Company company);
    CompanyDTO findCompanyByCompanyId(UUID companyId);
    void updateCompanyByCompanyId(UUID companyId, Company company);
}
