package de.hbrs.inf.inf_se2_wise23_teamname_not_found.control;


import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.AdvertisementCategoryDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.CompanyDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.*;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.factories.*;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.AdvertisementCategoryRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.AdvertisementRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.CompanyRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.EmploymentTypeRepository;

import lombok.AllArgsConstructor;

import org.springframework.stereotype.Component;

import java.time.*;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;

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

    public LinkedList<String> getEmployment() {
        List<EmploymentType> employmentTypes = employmentRepo.findAll();
        LinkedList<String> list = new LinkedList<>();

        for(int i = 0; i< employmentTypes.size(); i++){
            list.add(employmentTypes.get(i).getName());
        }

        return list;
    }

    public void createAdvertisement(CompanyDTO company, UUID advertisementId, long advertisementCategory, String title, LocalDateTime creationDate, LocalDate startOffDate, String qualifications,
                                    String workDescription, String benefits, String workHours, double minSalary, double maxSalary, EmploymentType employmentType) {

        AdvertisementCategory advertisementCategory1 = this.advertisementCategoryRepository.findAdvertisementCategoriesByName(advertisementCategory);

        Company company1 = this.companyRepo.findCompanyByCompanyId(company.getCompanyID());

        Advertisement advertisement = new Advertisement(null, title, advertisementCategory1, creationDate.toInstant(ZoneOffset.UTC), startOffDate.atStartOfDay(ZoneId.systemDefault()).toInstant(),
                company1.getUser().getContact(), company1.getUser().getAddress(), company1, qualifications, workDescription, benefits, workHours, minSalary, maxSalary, employmentType);

        this.advertisementRepository.save(advertisement);
    }
}
