package de.hbrs.inf.inf_se2_wise23_teamname_not_found.control;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.AdvertisementCategoryListIsEmptyException;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.AdvertisementListIsEmptyException;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.SalaryIsNullException;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.WorkHoursIsNullException;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.AdvertisementCategoryDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.AdvertisementDTO;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class FilterResultsControl {

    /*
    * Filter nach Kategorie, Arbeitszeit (von bis), Gehalt
    * */

    public List<AdvertisementDTO> filterByCategory(List<AdvertisementDTO> advertisementDTOList, List<AdvertisementCategoryDTO> advertisementCategoryDTOS) throws AdvertisementListIsEmptyException, AdvertisementCategoryListIsEmptyException {

        if(advertisementDTOList.isEmpty())
            throw new AdvertisementListIsEmptyException();

        if(advertisementCategoryDTOS.isEmpty())
            throw new AdvertisementCategoryListIsEmptyException();

        List<AdvertisementDTO> filteredResults = new ArrayList<>();

        for(AdvertisementDTO advertisement: advertisementDTOList){
            for(AdvertisementCategoryDTO category: advertisementCategoryDTOS){
                    if(advertisement.getAdvertisementCategory().getAdvertisement_category_id().equals(category.getAdvertisement_category_id())){
                        filteredResults.add(advertisement);
                }
            }
        }
        return filteredResults;
    }

    public List<AdvertisementDTO> filterBySalary(List<AdvertisementDTO> advertisementDTOList, Double minSalary) throws AdvertisementListIsEmptyException, SalaryIsNullException {

        if(advertisementDTOList.isEmpty())
            throw new AdvertisementListIsEmptyException();

        if(minSalary == null)
            throw new SalaryIsNullException();

        List<AdvertisementDTO> filteredResults = new ArrayList<>();

        for(AdvertisementDTO advertisement: advertisementDTOList){
                if(advertisement.getMinSalary() >= minSalary){
                    filteredResults.add(advertisement);
                }
        }
        return filteredResults;
    }

    public List<AdvertisementDTO> filterByWorkHours(List<AdvertisementDTO> advertisementDTOList, String workHours) throws Exception {

        if(advertisementDTOList.isEmpty())
            throw new AdvertisementListIsEmptyException();

        if(workHours == null)
            throw new WorkHoursIsNullException();

        List<AdvertisementDTO> filteredResults = new ArrayList<>();

        for(AdvertisementDTO advertisement: advertisementDTOList){
            if(advertisement.getWorkHours().equals(workHours)){
                filteredResults.add(advertisement);
            }
        }
        return filteredResults;
    }
}
