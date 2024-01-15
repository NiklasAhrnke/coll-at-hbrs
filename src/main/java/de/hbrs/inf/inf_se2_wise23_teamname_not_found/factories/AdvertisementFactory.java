package de.hbrs.inf.inf_se2_wise23_teamname_not_found.factories;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.AdvertisementDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Advertisement;
import lombok.NoArgsConstructor;

@NoArgsConstructor
public class AdvertisementFactory {
    public static Advertisement createAdvertisement(AdvertisementDTO advertisementDTO) {
        Advertisement advertisement = new Advertisement();
        advertisement.setTitle(advertisementDTO.getTitle());
        advertisement.setAdvertisementCategory(AdvertisementCategoryFactory.createAdvertisementCategory(advertisementDTO.getAdvertisementCategory()));
        advertisement.setCreationDate(advertisementDTO.getCreationDate());
        advertisement.setStartOffDate(advertisementDTO.getStartOffDate());
        advertisement.setContact(null);
        advertisement.setAddress(null);
        advertisement.setCompany(CompanyFactory.createCompany(advertisementDTO.getCompany()));
        advertisement.setQualifications(advertisementDTO.getQualifications());
        advertisement.setWorkDescription(advertisementDTO.getWorkDescription());
        advertisement.setBenefits(advertisementDTO.getBenefits());
        advertisement.setWorkHours(advertisementDTO.getWorkHours());
        advertisement.setMinSalary(advertisementDTO.getMinSalary());
        advertisement.setMaxSalary(advertisement.getMaxSalary());
        advertisement.setEmploymentType(EmploymentTypeFactory.createEmploymentType(advertisementDTO.getEmploymentType()));

        return advertisement;
    }



    public static AdvertisementDTO createAdvertisementDTO(Advertisement advertisement){
        AdvertisementDTO advertisementDTO = new AdvertisementDTO();
        advertisementDTO.setAdvertisementCategory(AdvertisementCategoryFactory.createAdvertisementCategoryDTO(advertisement.getAdvertisementCategory()));
        advertisementDTO.setAddress(AddressFactory.createAddressDTO(CompanyFactory.createCompanyDTO(advertisement.getCompany(), advertisement.getCompany().getUser(), advertisement.getContact(),advertisement.getAddress())));
        advertisementDTO.setBenefits(advertisement.getBenefits());
        advertisementDTO.setCompany(CompanyFactory.createCompanyDTO(advertisement.getCompany(), advertisement.getCompany().getUser(), advertisement.getContact(),advertisement.getAddress()));
        advertisementDTO.setContact(ContactFactory.createContactDTO(advertisement.getContact()));
        advertisementDTO.setCreationDate(advertisement.getCreationDate());
        advertisementDTO.setEmploymentType(EmploymentTypeFactory.createEmploymentTypeDTO(advertisement.getEmploymentType()));
        advertisementDTO.setMaxSalary(advertisement.getMaxSalary());
        advertisementDTO.setMinSalary(advertisement.getMinSalary());
        advertisementDTO.setQualifications(advertisement.getQualifications());
        advertisementDTO.setStartOffDate(advertisement.getStartOffDate());
        advertisementDTO.setTitle(advertisement.getTitle());
        advertisementDTO.setWorkDescription(advertisement.getWorkDescription());
        advertisementDTO.setWorkHours(advertisement.getWorkHours());

        return advertisementDTO;
    }
}
