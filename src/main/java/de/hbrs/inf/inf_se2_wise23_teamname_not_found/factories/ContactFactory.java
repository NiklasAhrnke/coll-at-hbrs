package de.hbrs.inf.inf_se2_wise23_teamname_not_found.factories;

import de.hbrs.inf.inf_se2_wise23_teamname_not_found.dtos.ContactDTO;
import de.hbrs.inf.inf_se2_wise23_teamname_not_found.entities.Contact;
import lombok.NoArgsConstructor;

@NoArgsConstructor
public class ContactFactory {
    public static Contact createContact(ContactDTO contactDTO) {
        Contact contact = new Contact();
        contact.setEmail(contactDTO.getEmail());
        contact.setPhoneNumber(contactDTO.getPhoneNumber());

        return contact;
    }

    public static ContactDTO createContactDTO(Contact contact) {
        ContactDTO contactDTO = new ContactDTO();
        contactDTO.setEmail(contact.getEmail());
        contactDTO.setPhoneNumber(contact.getPhoneNumber());
        return contactDTO;
    }
}
