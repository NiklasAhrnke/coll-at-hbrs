package de.hbrs.inf.inf_se2_wise23_teamname_not_found.factories;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.CompanyDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Company;
import lombok.NoArgsConstructor;

@NoArgsConstructor
public class CompanyFactory {
    public static Company createCompany(CompanyDTO companyDTO) {
        Company company = new Company();
        company.setCompanyId(companyDTO.getCompanyID());
        company.setName(companyDTO.getName());
        company.setIndustry(companyDTO.getIndustry());
        company.setSocialMediaLinkedIn(companyDTO.getSocialMediaLinkedIn());
        company.setSocialMediaXing(companyDTO.getSocialMediaXing());
        company.setSocialMediaX(companyDTO.getSocialMediaX());
        company.setSocialMediaInstagram(companyDTO.getSocialMediaInstagram());
        company.setSocialMediaFacebook(companyDTO.getSocialMediaFacebook());
        company.setSocialMediaTikTok(companyDTO.getSocialMediaTikTok());
        company.setRating(companyDTO.getRating());
        company.setRatingNumber(companyDTO.getRatingNumber());
        company.setUser(UserFactory.createUser(companyDTO.getUser()));
        System.out.println("Rating: " + company.getRating() + " " + company.getRatingNumber());
        return company;
    }

    public static CompanyDTO createCompanyDTO(Company company) {
        CompanyDTO companyDTO = new CompanyDTO();
        companyDTO.setCompanyID(company.getCompanyId());
        companyDTO.setName(company.getName());
        companyDTO.setIndustry(company.getIndustry());
        companyDTO.setSocialMediaLinkedIn(company.getSocialMediaLinkedIn());
        companyDTO.setSocialMediaX(company.getSocialMediaX());
        companyDTO.setSocialMediaInstagram(company.getSocialMediaInstagram());
        companyDTO.setSocialMediaFacebook(company.getSocialMediaFacebook());
        companyDTO.setSocialMediaTikTok(company.getSocialMediaTikTok());
        companyDTO.setRating(company.getRating());
        companyDTO.setRatingNumber(company.getRatingNumber());
        companyDTO.setSocialMediaXing(company.getSocialMediaXing());
        companyDTO.setUser(UserFactory.createUserDTO(company.getUser()));

        return companyDTO;
    }
}
