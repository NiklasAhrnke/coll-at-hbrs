package de.hbrs.inf.inf_se2_wise23_teamname_not_found.control;


import com.vaadin.flow.component.UI;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.control.exception.*;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.AdvertisementCategoryDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.AdvertisementDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.CompanyDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.*;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.factories.*;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.AdvertisementCategoryRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.AdvertisementRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.CompanyRepository;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories.EmploymentTypeRepository;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.PatternMatching;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.utils.SessionKeyStrings;
import lombok.AllArgsConstructor;

import org.hibernate.jdbc.Work;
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


    public void createAdvertisement(
            CompanyDTO company,
            UUID advertisementId,
            long advertisementCategory,
            String title,
            LocalDate creationDate,
            LocalDate startOffDate,
            String qualifications,
            String workDescription,
            String benefits,
            String workHours,
            Double minSalary,
            Double maxSalary,
            long employmentType
        ) throws MinSalarayInvalidException, MaxSalaryInvalidException, StartOffDateInvalidException, EmploymentTypeInvalidException, AdvertisementCategoryInvalidException, TitleInvalidException, DescriptionInvalidException, QualificationsInvalidException, WorkHoursInvalidException {
        if(advertisementCategory < 0) throw new AdvertisementCategoryInvalidException();
        if(employmentType < 0) throw new EmploymentTypeInvalidException();
        if(minSalary != null && minSalary < 0) throw new MinSalarayInvalidException();
        if(maxSalary != null && maxSalary < 0 || (maxSalary != null && minSalary != null && maxSalary < minSalary)) throw new MaxSalaryInvalidException();
        if(startOffDate == null || startOffDate.isBefore(LocalDate.now())) throw new StartOffDateInvalidException();
        if(!PatternMatching.checkPattern("[a-zA-Z\\d\\s]{1,256}", title)) throw new TitleInvalidException();
        if(!PatternMatching.checkPattern("[a-zA-Z\\d\\s]{1,8192}", workDescription)) throw new DescriptionInvalidException();
        if(!PatternMatching.checkPattern("[a-zA-Z\\d\\s]{1,8192}", qualifications)) throw new QualificationsInvalidException();
        if(!PatternMatching.checkPattern("[a-zA-Z\\d\\s]{1,64}", workHours)) throw new WorkHoursInvalidException();

        AdvertisementCategory advertisementCategory1 = this.advertisementCategoryRepository.findAdvertisementCategoriesByName(advertisementCategory);
        EmploymentType employmentType1 = this.employmentRepo.findEmploymentTypeByName(employmentType);
        Company company1 = this.companyRepo.findCompanyByCompanyId(company.getCompanyID());

        Advertisement advertisement = new Advertisement(
                advertisementId,
                title,
                advertisementCategory1,
                creationDate,
                startOffDate,
                company1.getUser().getContact(),
                company1.getUser().getAddress(),
                company1,
                qualifications,
                workDescription,
                benefits,
                workHours,
                minSalary,
                maxSalary,
                employmentType1);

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
