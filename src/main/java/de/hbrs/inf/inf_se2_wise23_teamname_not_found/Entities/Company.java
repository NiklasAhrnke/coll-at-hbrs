package de.hbrs.inf.inf_se2_wise23_teamname_not_found.Entities;

import lombok.Data;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;
import java.util.UUID;

@Entity
@Table
@Data
public class Company {

    @Id @GeneratedValue
    private UUID id;
    private String username;
    private String password;
    private String name;
    private String industry;
    private String description;
    private String street;
    private String houseNumber;
    private String postalCode;
    private String town;
    private String email;
    private String phoneNumber;
}
