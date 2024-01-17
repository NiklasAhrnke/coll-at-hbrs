package de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.Comparator;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.AdvertisementDTO;

import java.util.Comparator;

public class SalaryComparator implements Comparator<AdvertisementDTO> {

    @Override
    public int compare(AdvertisementDTO o1, AdvertisementDTO o2) {
        if(o1.getMinSalary()-o2.getMinSalary() == 0)
            return 0;
        return o1.getMinSalary()-o2.getMinSalary() < 0 ? 1 : -1;
    }
}
