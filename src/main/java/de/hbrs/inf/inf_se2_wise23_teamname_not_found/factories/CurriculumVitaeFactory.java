package de.hbrs.inf.inf_se2_wise23_teamname_not_found.factories;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.CurriculumVitaeDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.StudentDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.CurriculumVitae;
import lombok.NoArgsConstructor;

@NoArgsConstructor
public class CurriculumVitaeFactory {
    public static CurriculumVitae createCurriculumVitae(StudentDTO studentDTO) {
        return studentDTO.getCurriculumVitaeData() == null ? null : new CurriculumVitae(
                studentDTO.getCurriculumVitaeId(),
                studentDTO.getHash(),
                studentDTO.getCurriculumVitaeData()
        );
    }






    public static CurriculumVitae createCurriculumVitae(CurriculumVitaeDTO curriculumVitaeDTO) {
        CurriculumVitae curriculumVitae = new CurriculumVitae();
        curriculumVitae.setHash(curriculumVitaeDTO.getHash());
        curriculumVitae.setCurriculumVitaeData(curriculumVitaeDTO.getCurriculumVitaeData());

        return curriculumVitae;
    }

    public static CurriculumVitaeDTO createCurriculumVitaeDTO(CurriculumVitae curriculumVitae) {
        CurriculumVitaeDTO curriculumVitaeDTO = new CurriculumVitaeDTO();
        curriculumVitaeDTO.setHash(curriculumVitae.getHash());
        curriculumVitaeDTO.setCurriculumVitaeData(curriculumVitae.getCurriculumVitaeData());

        return curriculumVitaeDTO;
    }
}
