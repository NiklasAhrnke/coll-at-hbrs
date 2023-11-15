package de.hbrs.inf.inf_se2_wise23_teamname_not_found.factories;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.AddressDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Address;
import lombok.NoArgsConstructor;

@NoArgsConstructor
public class AddressFactory {
    public static Address createAddress(AddressDTO addressDTO) {
        Address address = new Address();
        address.setStreet(addressDTO.getStreet());
        address.setHouseNumber(addressDTO.getHouseNumber());
        address.setPostalCode(addressDTO.getPostalCode());
        address.setTown(addressDTO.getTown());

        return address;
    }

    public static AddressDTO createAddressDTO(Address address) {
        AddressDTO addressDTO = new AddressDTO();
        addressDTO.setStreet(address.getStreet());
        addressDTO.setHouseNumber(address.getHouseNumber());
        addressDTO.setPostalCode(address.getPostalCode());
        addressDTO.setTown(address.getTown());

        return addressDTO;
    }
}
