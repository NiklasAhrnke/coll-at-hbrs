package de.hbrs.inf.inf_se2_wise23_teamname_not_found.control;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.Comparator.AlphabeticalComparator;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.Comparator.DateComparator;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.Comparator.SalaryComparator;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.AdvertisementDTO;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class SortResultsControl{

    /*
    * Sortieren nach Alphabet, Erstelldatum, Gehalt
    * */

    public static List<AdvertisementDTO> sortByAlphabethicalOrder(List<AdvertisementDTO> advertisementDTOS){
        List<AdvertisementDTO> sortedResults = advertisementDTOS;
        AlphabeticalComparator comparator = new AlphabeticalComparator();
        sortedResults.sort(comparator);
        return sortedResults;
    }

    public List<AdvertisementDTO> sortByCreationDate(List<AdvertisementDTO> advertisementDTOS){
        List<AdvertisementDTO> sortedResults = advertisementDTOS;
        DateComparator comparator = new DateComparator();
        sortedResults.sort(comparator);
        return sortedResults;
    }

    public List<AdvertisementDTO> sortBySalary(List<AdvertisementDTO> advertisementDTOS){
        List<AdvertisementDTO> sortedResults = advertisementDTOS;
        SalaryComparator comparator = new SalaryComparator();
        sortedResults.sort(comparator);
        return sortedResults;
    }
}
