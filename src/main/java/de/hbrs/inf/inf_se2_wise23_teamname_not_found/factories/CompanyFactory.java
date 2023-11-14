package de.hbrs.inf.inf_se2_wise23_teamname_not_found.factories;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.CompanyDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Company;
import lombok.NoArgsConstructor;

@NoArgsConstructor
public class CompanyFactory {
    public static Company createCompany(CompanyDTO companyDTO) {
        Company company = new Company();
        company.setName(companyDTO.getName());
        company.setIndustry(companyDTO.getIndustry());
        company.setSocialMediaLinkedIn(companyDTO.getSocialMediaLinkedIn());
        company.setSocialMediaXing(companyDTO.getSocialMediaXing());
        company.setSocialMediaX(companyDTO.getSocialMediaX());
        company.setSocialMediaInstagram(companyDTO.getSocialMediaInstagram());
        company.setSocialMediaFacebook(companyDTO.getSocialMediaFacebook());
        company.setSocialMediaTikTok(companyDTO.getSocialMediaTikTok());
        company.setRating(company.getRating());
        company.setRatingNumber(company.getRatingNumber());
        company.setUser(UserFactory.createUser(companyDTO.getUser()));

        return company;
    }
}
