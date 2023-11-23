package de.hbrs.inf.inf_se2_wise23_teamname_not_found.factories;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.CompanyDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.ContactDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.StudentDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Contact;
import lombok.NoArgsConstructor;

@NoArgsConstructor
public class ContactFactory {
    public static Contact createContact(CompanyDTO companyDTO) {
        return new Contact(
                companyDTO.getContactId(),
                companyDTO.getEmail(),
                companyDTO.getPhone_number()
        );
    }

    public static Contact createContact(StudentDTO studentDTO) {
        return new Contact(
                studentDTO.getContactId(),
                studentDTO.getEmail(),
                studentDTO.getPhone_number()
        );
    }





    public static Contact createContact(ContactDTO contactDTO) {
        Contact contact = new Contact();
        contact.setContactId(contactDTO.getContactID());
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
}
