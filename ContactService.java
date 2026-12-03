import java.util.HashMap;
import java.util.Map;

/** Manages contacts in memory, keyed by their immutable IDs. */
public class ContactService {
    private final Map<String, Contact> contacts = new HashMap<>();

    public void addContact(Contact contact) {
        if (contact == null) {
            throw new IllegalArgumentException("Contact must not be null.");
        }
        if (contacts.putIfAbsent(contact.getContactId(), contact) != null) {
            throw new IllegalArgumentException("Contact ID already exists.");
        }
    }

    public Contact getContact(String contactId) {
        if (contactId == null || !contacts.containsKey(contactId)) {
            throw new IllegalArgumentException("Contact ID not found.");
        }
        return contacts.get(contactId);
    }

    public void deleteContact(String contactId) {
        getContact(contactId); // Reject unknown IDs before changing storage.
        contacts.remove(contactId);
    }

    public void updateFirstName(String contactId, String firstName) {
        getContact(contactId).setFirstName(firstName);
    }

    public void updateLastName(String contactId, String lastName) {
        getContact(contactId).setLastName(lastName);
    }

    public void updatePhone(String contactId, String phone) {
        getContact(contactId).setPhone(phone);
    }

    public void updateAddress(String contactId, String address) {
        getContact(contactId).setAddress(address);
    }
}
