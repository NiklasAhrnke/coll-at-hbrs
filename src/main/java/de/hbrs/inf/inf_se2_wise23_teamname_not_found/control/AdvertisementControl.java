package de.hbrs.inf.inf_se2_wise23_teamname_not_found.control;


import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.AdvertisementDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.CompanyDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.StudentDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.*;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.factories.*;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.AddressRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.AdvertisementCategoryRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.CompanyRepository;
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
    @Autowired
    CompanyRepository companyRepo;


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

    public void createAdvertisement(AdvertisementDTO add, User user) {
        add.setAdvertisementCategory(AdvertisementCategoryFactory.createAdvertisementCategoryDTO(repo.findAdvertisementCategoriesByName(add.getAdvertisement_category_name())));
        add.setEmploymentType(EmploymentTypeFactory.createEmploymentTypeDTO(employmentRepo.findEmploymentTypeByName(add.getEmployment_type_name())));
        Company company = companyRepo.findCompanyByUser(user);
        add.setCompany(CompanyFactory.createCompanyDTO(company,user,user.getContact(), user.getAddress()));
        add.setContact(ContactFactory.createContactDTO(user.getContact()));
        add.setAddress(AddressFactory.createAddressDTO(add.getCompany()));

        Advertisement advertisement = AdvertisementFactory.createAdvertisement(add);



    }

}
