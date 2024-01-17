package de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.Comparator;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.AdvertisementDTO;

import java.util.Comparator;

public class AlphabeticalComparator implements Comparator <AdvertisementDTO> {

    @Override
    public int compare(AdvertisementDTO o1, AdvertisementDTO o2) {
        return o1.getTitle().compareTo(o2.getTitle());
    }
}
