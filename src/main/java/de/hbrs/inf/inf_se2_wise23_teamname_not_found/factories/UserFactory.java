package de.hbrs.inf.inf_se2_wise23_teamname_not_found.factories;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.CompanyDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.StudentDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.User;
import lombok.NoArgsConstructor;

@NoArgsConstructor
public class UserFactory {
    public static User createUser(CompanyDTO companyDTO) {
        return new User(
                companyDTO.getUserId(),
                companyDTO.getUsername(),
                companyDTO.getPassword(),
                companyDTO.getDescription(),
                companyDTO.getPicture(),
                companyDTO.getDeprecated(),
                ContactFactory.createContact(companyDTO),
                AddressFactory.createAddress(companyDTO)
        );
    }

    public static User createUser(StudentDTO studentDTO) {
        return new User(
                studentDTO.getUserId(),
                studentDTO.getUsername(),
                studentDTO.getPassword(),
                studentDTO.getDescription(),
                studentDTO.getPicture(),
                studentDTO.getDeprecated(),
                ContactFactory.createContact(studentDTO),
                AddressFactory.createAddress(studentDTO)
        );
    }
}
