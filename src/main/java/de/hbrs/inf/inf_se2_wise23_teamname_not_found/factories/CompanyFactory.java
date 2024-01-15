package de.hbrs.inf.inf_se2_wise23_teamname_not_found.factories;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.CompanyDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Address;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Company;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Contact;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.User;
import lombok.NoArgsConstructor;

@NoArgsConstructor
public class CompanyFactory {
    public static Company createCompany(CompanyDTO companyDTO) {
        return new Company(
                companyDTO.getCompanyID(),
                companyDTO.getName(),
                companyDTO.getIndustry(),
                companyDTO.getSocialMediaLinkedIn(),
                companyDTO.getSocialMediaXing(),
                companyDTO.getSocialMediaX(),
                companyDTO.getSocialMediaInstagram(),
                companyDTO.getSocialMediaFacebook(),
                companyDTO.getSocialMediaTikTok(),
                companyDTO.getRating(),
                companyDTO.getRatingNumber(),
                UserFactory.createUser(companyDTO)
        );
    }

    public static CompanyDTO createCompanyDTO(Company company, User user, Contact contact, Address address) {
        return new CompanyDTO(
                company.getCompanyId(),
                company.getName(),
                company.getIndustry(),
                company.getSocialMediaLinkedIn(),
                company.getSocialMediaXing(),
                company.getSocialMediaX(),
                company.getSocialMediaInstagram(),
                company.getSocialMediaFacebook(),
                company.getSocialMediaTikTok(),
                company.getRating(),
                company.getRatingNumber(),
                user.getUserId(),
                user.getUsername(),
                user.getPassword(),
                user.getDescription(),
                user.getPicture(),
                user.getDeprecated(),
                contact.getContactId(),
                contact.getEmail(),
                contact.getPhone_number(),
                address.getAddressId(),
                address.getStreet(),
                address.getHouseNumber(),
                address.getPostalCode(),
                address.getTown()
        );
    }

}
