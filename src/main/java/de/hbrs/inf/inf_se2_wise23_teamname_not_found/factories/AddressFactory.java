package de.hbrs.inf.inf_se2_wise23_teamname_not_found.factories;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.AddressDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.CompanyDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.StudentDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Address;
import lombok.NoArgsConstructor;

@NoArgsConstructor
public class AddressFactory {
    public static Address createAddress(CompanyDTO companyDTO) {
        return new Address(
                companyDTO.getAddressId(),
                companyDTO.getStreet(),
                companyDTO.getHouseNumber(),
                companyDTO.getPostalCode(),
                companyDTO.getTown()
        );
    }

    public static Address createAddress(StudentDTO studentDTO) {
        return new Address(
                studentDTO.getAddressId(),
                studentDTO.getStreet(),
                studentDTO.getHouseNumber(),
                studentDTO.getPostalCode(),
                studentDTO.getTown()
        );
    }

    public static AddressDTO createAddressDTO(CompanyDTO companyDTO) {
        return new AddressDTO(
                companyDTO.getAddressId(),
                companyDTO.getStreet(),
                companyDTO.getHouseNumber(),
                companyDTO.getPostalCode(),
                companyDTO.getTown()
        );
    }

}
