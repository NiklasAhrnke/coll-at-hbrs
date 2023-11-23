package de.hbrs.inf.inf_se2_wise23_teamname_not_found.repositories;

import com.github.dockerjava.core.dockerfile.DockerfileStatement;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Address;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface AddressRepository extends JpaRepository<Address, UUID> {
    Address findAddressByAddressId(UUID addressId);
}
