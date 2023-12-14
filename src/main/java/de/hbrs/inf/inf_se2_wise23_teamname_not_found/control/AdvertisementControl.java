package de.hbrs.inf.inf_se2_wise23_teamname_not_found.control;


import com.vaadin.flow.component.UI;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.AdvertisementCategoryDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.AdvertisementDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.*;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.factories.*;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.AdvertisementCategoryRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.CompanyRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.EmploymentTypeRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.SessionKeyStrings;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

@Component
@AllArgsConstructor
public class AdvertisementControl {

    private final AdvertisementCategoryRepository repo;
    private final EmploymentTypeRepository employmentRepo;
    private final CompanyRepository companyRepo;

    public List<AdvertisementCategory> getAll(){
        return repo.findAll();
    }

    public List<AdvertisementCategoryDTO> getAllDTOs(){
        List<AdvertisementCategory> advertisementCategories = repo.findAll();
        List<AdvertisementCategoryDTO> advertisementCategoryDTOS = new ArrayList<>();
        // transform into DTOs
        for(AdvertisementCategory advertisementCategory : advertisementCategories){
            AdvertisementCategoryDTO advertisementCategoryDTO =
                    AdvertisementCategoryFactory.createAdvertisementCategoryDTO(advertisementCategory);
            advertisementCategoryDTOS.add(advertisementCategoryDTO);
        }
        return advertisementCategoryDTOS;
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

    public void createAdvertisement(AdvertisementDTO add) {
        User currentUser = (User) UI.getCurrent().getSession().getAttribute(SessionKeyStrings.CURRENT_USER);
        add.setAdvertisementCategory(AdvertisementCategoryFactory.createAdvertisementCategoryDTO(repo.findAdvertisementCategoriesByName(add.getAdvertisement_category_name())));
        add.setEmploymentType(EmploymentTypeFactory.createEmploymentTypeDTO(employmentRepo.findEmploymentTypeByName(add.getEmployment_type_name())));
        Company company = companyRepo.findCompanyByUser(currentUser);
        add.setCompany(CompanyFactory.createCompanyDTO(company,currentUser,currentUser.getContact(), currentUser.getAddress()));
        add.setContact(ContactFactory.createContactDTO(currentUser.getContact()));
        add.setAddress(AddressFactory.createAddressDTO(add.getCompany()));

        Advertisement advertisement = AdvertisementFactory.createAdvertisement(add);
    }

}
