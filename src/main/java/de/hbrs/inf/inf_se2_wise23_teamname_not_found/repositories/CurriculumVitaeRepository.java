package de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.CurriculumVitae;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface CurriculumVitaeRepository extends JpaRepository<CurriculumVitae, UUID> {
    CurriculumVitae findCurriculumVitaeByCurriculumVitaeId(UUID curriculumVitaeId);
    CurriculumVitae findCurriculumVitaeByHash(String hash);
    boolean existsByHash(String hash);
}
