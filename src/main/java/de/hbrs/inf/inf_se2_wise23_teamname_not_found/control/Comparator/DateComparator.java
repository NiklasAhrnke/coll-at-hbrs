package de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.Comparator;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.AdvertisementDTO;

import java.util.Comparator;

public class DateComparator implements Comparator<AdvertisementDTO> {

    @Override
    public int compare(AdvertisementDTO o1, AdvertisementDTO o2) {
        return -1 * (o1.getCreationDate().compareTo(o2.getCreationDate()));
    }
}
