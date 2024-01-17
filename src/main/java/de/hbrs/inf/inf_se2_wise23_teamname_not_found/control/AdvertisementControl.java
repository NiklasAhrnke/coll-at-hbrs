package de.hbrs.inf.inf_se2_wise23_teamname_not_found.control;


import com.vaadin.flow.component.UI;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.AdvertisementCategoryDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.AdvertisementDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.CompanyDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.EmploymentTypeDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.*;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.factories.*;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.AdvertisementCategoryRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.AdvertisementRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.CompanyRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.EmploymentTypeRepository;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.services.TranslationProvider;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.SessionKeyStrings;
import lombok.AllArgsConstructor;

import org.springframework.stereotype.Component;

import java.time.*;
import java.util.*;

@Component
@AllArgsConstructor
public class AdvertisementControl {

    private final AdvertisementRepository advertisementRepository;
    private final AdvertisementCategoryRepository advertisementCategoryRepository;
    private final EmploymentTypeRepository employmentRepo;
    private final CompanyRepository companyRepo;

    public List<AdvertisementCategory> getAll(){
        return advertisementCategoryRepository.findAll();
    }

    public List<AdvertisementCategoryDTO> getAllDTOs(){
        List<AdvertisementCategory> advertisementCategories = advertisementCategoryRepository.findAll();
        List<AdvertisementCategoryDTO> advertisementCategoryDTOS = new ArrayList<>();
        // transform into DTOs
        for(AdvertisementCategory advertisementCategory : advertisementCategories){
            AdvertisementCategoryDTO advertisementCategoryDTO =
                    AdvertisementCategoryFactory.createAdvertisementCategoryDTO(advertisementCategory);
            advertisementCategoryDTOS.add(advertisementCategoryDTO);
        }
        return advertisementCategoryDTOS;
    }

    public LinkedList<Long> getNameList() {
        List<AdvertisementCategory> category = advertisementCategoryRepository.findAll();

        LinkedList<Long> list = new LinkedList<>();
        for(int i = 0; i < category.size(); i++){
            list.add(category.get(i).getName());
        }

        return list;
    }


    public void createAdvertisement(CompanyDTO company, UUID advertisementId, long advertisementCategory, String title, LocalDate creationDate, LocalDate startOffDate, String qualifications,
                                    String workDescription, String benefits, String workHours, double minSalary, double maxSalary, long employmentType) {
        if(advertisementCategory < 0 || employmentType < 0){
            return;
        }
        System.out.println("adCat: " + advertisementCategory + " ; "+ employmentType);
        AdvertisementCategory advertisementCategory1 = this.advertisementCategoryRepository.findAdvertisementCategoriesByName(advertisementCategory);
        EmploymentType employmentType1 = this.employmentRepo.findEmploymentTypeByName(employmentType);
        System.out.println(advertisementCategory1);
        System.out.println(employmentType1);
        Company company1 = this.companyRepo.findCompanyByCompanyId(company.getCompanyID());

        Advertisement advertisement = new Advertisement(advertisementId, title, advertisementCategory1, creationDate, startOffDate,
                company1.getUser().getContact(), company1.getUser().getAddress(), company1, qualifications, workDescription, benefits, workHours, minSalary, maxSalary, employmentType1);
        System.out.println("---------------------------------------------------------");
        System.out.println(advertisement.getAdvertisementCategory());
        System.out.println(advertisement.getEmploymentType());
        this.advertisementRepository.save(advertisement);
    }

    public List<AdvertisementDTO> getAllForCurrentUser() {
        CompanyDTO user = (CompanyDTO) UI.getCurrent().getSession().getAttribute(SessionKeyStrings.CURRENT_USER);
        List<Advertisement> advertisement = this.advertisementRepository.findAdvertisementsByCompany_CompanyId(user.getCompanyID());
        return AdvertisementFactory.createAdvertisementDTO(advertisement);
    }

    public AdvertisementDTO getBean(UUID id) {
        if(id == null){
            return null;
        }
        Advertisement advertisement = advertisementRepository.findAdvertisementByAdvertisementId(id);
        return advertisement == null ? null : AdvertisementFactory.createAdvertisementDTO(advertisement);
    }
}
