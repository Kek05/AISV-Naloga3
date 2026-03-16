package si.um.feri.tretjanaloga.service.validator;

import si.um.feri.tretjanaloga.vao.Contact;

public class ContactValidator {
    public static void validateContact(Contact contact) {
        if(contact == null) {
            throw new IllegalArgumentException("Contact should not be null");
        }
        if(contact.getEmail() == null || contact.getEmail().isEmpty()) {
            throw new IllegalArgumentException("Email should not be empty");
        }
        if(contact.getPhoneNumbers() == null || contact.getPhoneNumbers().isEmpty()) {
            throw new IllegalArgumentException("Phone numbers should not be empty");
        }
        if(contact.getLocations() == null || contact.getLocations().isEmpty()) {
            throw new IllegalArgumentException("Locations should not be empty");
        }
    }
}
