package de.hbrs.inf.inf_se2_wise23_teamname_not_found.factories;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.CurriculumVitaeDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.CurriculumVitae;
import lombok.NoArgsConstructor;

@NoArgsConstructor
public class CurriculumVitaeFactory {
    public static CurriculumVitae createCurriculumVitae(CurriculumVitaeDTO curriculumVitaeDTO) {
        CurriculumVitae curriculumVitae = new CurriculumVitae();
        curriculumVitae.setHash(curriculumVitaeDTO.getHash());
        curriculumVitae.setCurriculumVitaeData(curriculumVitaeDTO.getCurriculumVitaeData());

        return curriculumVitae;
    }
}
