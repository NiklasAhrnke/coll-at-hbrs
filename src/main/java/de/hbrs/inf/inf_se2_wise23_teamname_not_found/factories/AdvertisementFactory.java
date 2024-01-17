package de.hbrs.inf.inf_se2_wise23_teamname_not_found.factories;

import com.vaadin.flow.component.combobox.ComboBox;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.AdvertisementDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Advertisement;
import lombok.NoArgsConstructor;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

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
        advertisement.setAdvertisementId(advertisementDTO.getAdvertisementID());
        return advertisement;
    }



    public static AdvertisementDTO createAdvertisementDTO(Advertisement advertisement){
        AdvertisementDTO advertisementDTO = new AdvertisementDTO();
        advertisementDTO.setAdvertisementID(advertisement.getAdvertisementId());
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
        advertisementDTO.setAdvertisementID(advertisement.getAdvertisementId());
        advertisementDTO.setEmployment_type_name(advertisement.getEmploymentType().getName());
        advertisementDTO.setAdvertisement_category_name(advertisement.getAdvertisementCategory().getName());
        return advertisementDTO;
    }
    public static List<AdvertisementDTO> createAdvertisementDTO(List<Advertisement> advertisementList){
        List<AdvertisementDTO> advertisementDTOList = new LinkedList<>();
        for(Advertisement advertisement : advertisementList){
            advertisementDTOList.add(createAdvertisementDTO(advertisement));
        }
        return  advertisementDTOList;
    }
    public static List<Advertisement> createAdvertisement(List<AdvertisementDTO> advertisementDTOList){
        List<Advertisement> advertisementList = new LinkedList<>();
        for(AdvertisementDTO advertisementDTO : advertisementDTOList){
            advertisementList.add(createAdvertisement(advertisementDTO));
        }
        return  advertisementList;
    }

    public static <S> int getIndex(S[] categories, ComboBox<S> advertisementType) {
        System.out.println("Categories: " + Arrays.stream(categories).toList());
        System.out.println("Search: " + advertisementType.getValue());
        for(int i = 0; i < categories.length; i++){
            if(categories[i].equals(advertisementType.getValue())){
                return i;
            }
        }
        return -1;
    }
    public static <S> int getIndex(S[] categories, S search) {
        for(int i = 0; i < categories.length; i++){
            if(categories[i].equals(search)){
                return i;
            }
        }
        return -1;
    }
}
