package de.hbrs.inf.inf_se2_wise23_teamname_not_found.control;


import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.AdvertisementDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.StudentDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.*;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.factories.AdvertisementFactory;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.factories.ContactFactory;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.factories.StudentFactory;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.AdvertisementCategoryRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.EmploymentTypeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.LinkedList;
import java.util.List;

@Component
public class AdvertisementControl {
    @Autowired
    AdvertisementCategoryRepository repo;
    @Autowired
    EmploymentTypeRepository employmentRepo;

    public List<AdvertisementCategory> getAll(){
        return repo.findAll();
    }
    public LinkedList<String> getNameList() {

        List<AdvertisementCategory> category = repo.findAll();

        LinkedList<String> list = new LinkedList<>();
        for(int i = 0; i < category.size(); i++){
            list.add(category.get(i).getName());

        }


        return list;
    }

    public LinkedList<String> getEmployment() {
        List<EmploymentType> employmentTypes = employmentRepo.findAll();
        LinkedList<String> list = new LinkedList<>();
        for(int i = 0; i< employmentTypes.size(); i++){
            list.add(employmentTypes.get(i).getName());
        }
        return list;
    }

    public void createAdvertisement(AdvertisementDTO add) {
        Advertisement advertisement = AdvertisementFactory.createAdvertisement(add);



    }

}
