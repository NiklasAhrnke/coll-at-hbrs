package de.hbrs.inf.inf_se2_wise23_teamname_not_found.factories;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.CompanyDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.ContactDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.StudentDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Contact;
import lombok.NoArgsConstructor;

@NoArgsConstructor
public class ContactFactory {
    public static Contact createContact(ContactDTO contactDTO) {
        Contact contact = new Contact();
        contact.setContactId(contactDTO.getContactID());
        contact.setEmail(contactDTO.getEmail());
        contact.setPhone_number(contactDTO.getPhone_number());

        return contact;
    }

    public static Contact createContact(StudentDTO contactDTO) {
        Contact contact = new Contact();
        contact.setContactId(contactDTO.getContactId());
        contact.setEmail(contactDTO.getEmail());
        contact.setPhone_number(contactDTO.getPhone_number());

        return contact;
    }

    public static ContactDTO createContactDTO(Contact contact) {
        ContactDTO contactDTO = new ContactDTO();
        contactDTO.setContactID(contact.getContactId());
        contactDTO.setEmail(contact.getEmail());
        contactDTO.setPhone_number(contact.getPhone_number());
        return contactDTO;
    }

    public static Contact createContact(CompanyDTO companyDTO) {
        Contact contact = new Contact();
        contact.setContactId(companyDTO.getContactId());
        contact.setEmail(companyDTO.getEmail());
        contact.setPhone_number(companyDTO.getPhone_number());
        return contact;
    }

    public static ContactDTO createContactDTO(CompanyDTO companyDTO) {
        ContactDTO contactDTO = new ContactDTO();
        contactDTO.setContactID(companyDTO.getContactId());
        contactDTO.setEmail(companyDTO.getEmail());
        contactDTO.setPhone_number(companyDTO.getPhone_number());
        return contactDTO;
    }
}
