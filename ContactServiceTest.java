import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;

class ContactServiceTest {
    private ContactService service;
    private Contact contact;

    @BeforeEach
    void setUp() {
        service = new ContactService();
        contact = new Contact("ID001", "Alex", "Smith", "0123456789", "123 Main Street");
        service.addContact(contact);
    }

    @Test
    void addsDistinctContacts() {
        Contact second = new Contact("ID002", "Alex", "Smith", "0123456789", "123 Main Street");
        service.addContact(second);
        assertSame(contact, service.getContact("ID001"));
        assertSame(second, service.getContact("ID002"));
    }

    @Test
    void rejectsDuplicateWithoutReplacingOriginal() {
        Contact duplicate = new Contact("ID001", "Other", "Person", "1111111111", "Other address");
        assertThrows(IllegalArgumentException.class, () -> service.addContact(duplicate));
        assertSame(contact, service.getContact("ID001"));
    }

    @Test
    void rejectsNullContact() {
        assertThrows(IllegalArgumentException.class, () -> service.addContact(null));
    }

    @Test
    void deletesOnlyRequestedContact() {
        Contact second = new Contact("ID002", "Alex", "Smith", "0123456789", "123 Main Street");
        service.addContact(second);
        service.deleteContact("ID001");
        assertThrows(IllegalArgumentException.class, () -> service.getContact("ID001"));
        assertSame(second, service.getContact("ID002"));
    }

    @Test
    void allowsReuseOfDeletedId() {
        service.deleteContact("ID001");
        service.addContact(contact);
        assertSame(contact, service.getContact("ID001"));
    }

    @Test
    void rejectsMissingAndNullIds() {
        assertThrows(IllegalArgumentException.class, () -> service.getContact("missing"));
        assertThrows(IllegalArgumentException.class, () -> service.getContact(null));
        assertThrows(IllegalArgumentException.class, () -> service.deleteContact("missing"));
        assertThrows(IllegalArgumentException.class, () -> service.deleteContact(null));
    }

    @Test
    void updatesOnlyFirstName() {
        Contact second = new Contact("ID002", "Alex", "Smith", "0123456789", "123 Main Street");
        service.addContact(second);
        service.updateFirstName("ID001", "Jordan");
        Contact updated = service.getContact("ID001");
        assertEquals("ID001", updated.getContactId());
        assertEquals("Jordan", updated.getFirstName());
        assertEquals("Smith", updated.getLastName());
        assertEquals("0123456789", updated.getPhone());
        assertEquals("123 Main Street", updated.getAddress());
        assertEquals("Alex", second.getFirstName());
    }

    @Test
    void rejectsInvalidFirstNameUpdate() {
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("ID001", null));
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("ID001", "AAAAAAAAAAA"));
        assertEquals("Alex", service.getContact("ID001").getFirstName());
    }

    @Test
    void rejectsUnknownIdForFirstName() {
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName("missing", "Jordan"));
        assertThrows(IllegalArgumentException.class, () -> service.updateFirstName(null, "Jordan"));
        assertEquals("Alex", contact.getFirstName());
    }

    @Test
    void updatesOnlyLastName() {
        Contact second = new Contact("ID002", "Alex", "Smith", "0123456789", "123 Main Street");
        service.addContact(second);
        service.updateLastName("ID001", "Brown");
        Contact updated = service.getContact("ID001");
        assertEquals("ID001", updated.getContactId());
        assertEquals("Alex", updated.getFirstName());
        assertEquals("Brown", updated.getLastName());
        assertEquals("0123456789", updated.getPhone());
        assertEquals("123 Main Street", updated.getAddress());
        assertEquals("Smith", second.getLastName());
    }

    @Test
    void rejectsInvalidLastNameUpdate() {
        assertThrows(IllegalArgumentException.class, () -> service.updateLastName("ID001", null));
        assertThrows(IllegalArgumentException.class, () -> service.updateLastName("ID001", "AAAAAAAAAAA"));
        assertEquals("Smith", service.getContact("ID001").getLastName());
    }

    @Test
    void rejectsUnknownIdForLastName() {
        assertThrows(IllegalArgumentException.class, () -> service.updateLastName("missing", "Brown"));
        assertThrows(IllegalArgumentException.class, () -> service.updateLastName(null, "Brown"));
        assertEquals("Smith", contact.getLastName());
    }

    @Test
    void updatesOnlyPhone() {
        Contact second = new Contact("ID002", "Alex", "Smith", "0123456789", "123 Main Street");
        service.addContact(second);
        service.updatePhone("ID001", "9876543210");
        Contact updated = service.getContact("ID001");
        assertEquals("ID001", updated.getContactId());
        assertEquals("Alex", updated.getFirstName());
        assertEquals("Smith", updated.getLastName());
        assertEquals("9876543210", updated.getPhone());
        assertEquals("123 Main Street", updated.getAddress());
        assertEquals("0123456789", second.getPhone());
    }

    @Test
    void rejectsInvalidPhoneUpdate() {
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("ID001", null));
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("ID001", "123"));
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("ID001", "12345678901"));
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("ID001", "123456789A"));
        assertEquals("0123456789", service.getContact("ID001").getPhone());
    }

    @Test
    void rejectsUnknownIdForPhone() {
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone("missing", "9876543210"));
        assertThrows(IllegalArgumentException.class, () -> service.updatePhone(null, "9876543210"));
        assertEquals("0123456789", contact.getPhone());
    }

    @Test
    void updatesOnlyAddress() {
        Contact second = new Contact("ID002", "Alex", "Smith", "0123456789", "123 Main Street");
        service.addContact(second);
        service.updateAddress("ID001", "456 Oak Avenue");
        Contact updated = service.getContact("ID001");
        assertEquals("ID001", updated.getContactId());
        assertEquals("Alex", updated.getFirstName());
        assertEquals("Smith", updated.getLastName());
        assertEquals("0123456789", updated.getPhone());
        assertEquals("456 Oak Avenue", updated.getAddress());
        assertEquals("123 Main Street", second.getAddress());
    }

    @Test
    void rejectsInvalidAddressUpdate() {
        assertThrows(IllegalArgumentException.class, () -> service.updateAddress("ID001", null));
        assertThrows(IllegalArgumentException.class, () -> service.updateAddress("ID001", "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA"));
        assertEquals("123 Main Street", service.getContact("ID001").getAddress());
    }

    @Test
    void rejectsUnknownIdForAddress() {
        assertThrows(IllegalArgumentException.class, () -> service.updateAddress("missing", "456 Oak Avenue"));
        assertThrows(IllegalArgumentException.class, () -> service.updateAddress(null, "456 Oak Avenue"));
        assertEquals("123 Main Street", contact.getAddress());
    }
}
