import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ContactTest {
    private Contact validContact() { return new Contact("ID001", "Alex", "Smith", "0123456789", "123 Main Street"); }

    @Test
    void constructorStoresAllFields() {
        Contact contact = validContact();
        assertEquals("ID001", contact.getContactId());
        assertEquals("Alex", contact.getFirstName());
        assertEquals("Smith", contact.getLastName());
        assertEquals("0123456789", contact.getPhone());
        assertEquals("123 Main Street", contact.getAddress());
    }

    @Test
    void acceptsMaximumContactId() {
        assertEquals("AAAAAAAAAA", new Contact("AAAAAAAAAA", "Alex", "Smith", "0123456789", "123 Main Street").getContactId());
    }

    @Test
    void rejectsInvalidContactIdInConstructor() {
        assertThrows(IllegalArgumentException.class, () -> new Contact(null, "Alex", "Smith", "0123456789", "123 Main Street"));
        assertThrows(IllegalArgumentException.class, () -> new Contact("AAAAAAAAAAA", "Alex", "Smith", "0123456789", "123 Main Street"));
    }

    @Test
    void acceptsMaximumFirstName() {
        assertEquals("AAAAAAAAAA", new Contact("ID001", "AAAAAAAAAA", "Smith", "0123456789", "123 Main Street").getFirstName());
    }

    @Test
    void rejectsInvalidFirstNameInConstructor() {
        assertThrows(IllegalArgumentException.class, () -> new Contact("ID001", null, "Smith", "0123456789", "123 Main Street"));
        assertThrows(IllegalArgumentException.class, () -> new Contact("ID001", "AAAAAAAAAAA", "Smith", "0123456789", "123 Main Street"));
    }

    @Test
    void updatesFirstName() {
        Contact contact = validContact();
        contact.setFirstName("Jordan");
        assertEquals("Jordan", contact.getFirstName());
        contact.setFirstName("AAAAAAAAAA");
        assertEquals("AAAAAAAAAA", contact.getFirstName());
        assertEquals("ID001", contact.getContactId());
    }

    @Test
    void rejectsInvalidFirstNameInSetter() {
        Contact contact = validContact();
        assertThrows(IllegalArgumentException.class, () -> contact.setFirstName(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setFirstName("AAAAAAAAAAA"));
        assertEquals("Alex", contact.getFirstName());
    }

    @Test
    void acceptsMaximumLastName() {
        assertEquals("AAAAAAAAAA", new Contact("ID001", "Alex", "AAAAAAAAAA", "0123456789", "123 Main Street").getLastName());
    }

    @Test
    void rejectsInvalidLastNameInConstructor() {
        assertThrows(IllegalArgumentException.class, () -> new Contact("ID001", "Alex", null, "0123456789", "123 Main Street"));
        assertThrows(IllegalArgumentException.class, () -> new Contact("ID001", "Alex", "AAAAAAAAAAA", "0123456789", "123 Main Street"));
    }

    @Test
    void updatesLastName() {
        Contact contact = validContact();
        contact.setLastName("Brown");
        assertEquals("Brown", contact.getLastName());
        contact.setLastName("AAAAAAAAAA");
        assertEquals("AAAAAAAAAA", contact.getLastName());
        assertEquals("ID001", contact.getContactId());
    }

    @Test
    void rejectsInvalidLastNameInSetter() {
        Contact contact = validContact();
        assertThrows(IllegalArgumentException.class, () -> contact.setLastName(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setLastName("AAAAAAAAAAA"));
        assertEquals("Smith", contact.getLastName());
    }

    @Test
    void acceptsMaximumPhone() {
        assertEquals("0000000000", new Contact("ID001", "Alex", "Smith", "0000000000", "123 Main Street").getPhone());
    }

    @Test
    void rejectsInvalidPhoneInConstructor() {
        assertThrows(IllegalArgumentException.class, () -> new Contact("ID001", "Alex", "Smith", null, "123 Main Street"));
        assertThrows(IllegalArgumentException.class, () -> new Contact("ID001", "Alex", "Smith", "123456789", "123 Main Street"));
        assertThrows(IllegalArgumentException.class, () -> new Contact("ID001", "Alex", "Smith", "12345678901", "123 Main Street"));
        assertThrows(IllegalArgumentException.class, () -> new Contact("ID001", "Alex", "Smith", "123456789A", "123 Main Street"));
        assertThrows(IllegalArgumentException.class, () -> new Contact("ID001", "Alex", "Smith", "123-456789", "123 Main Street"));
        assertThrows(IllegalArgumentException.class, () -> new Contact("ID001", "Alex", "Smith", "１２３４５６７８９０", "123 Main Street"));
    }

    @Test
    void updatesPhone() {
        Contact contact = validContact();
        contact.setPhone("9876543210");
        assertEquals("9876543210", contact.getPhone());
        contact.setPhone("0000000000");
        assertEquals("0000000000", contact.getPhone());
        assertEquals("ID001", contact.getContactId());
    }

    @Test
    void rejectsInvalidPhoneInSetter() {
        Contact contact = validContact();
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone("123456789"));
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone("12345678901"));
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone("123456789A"));
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone("123-456789"));
        assertThrows(IllegalArgumentException.class, () -> contact.setPhone("１２３４５６７８９０"));
        assertEquals("0123456789", contact.getPhone());
    }

    @Test
    void acceptsMaximumAddress() {
        assertEquals("AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA", new Contact("ID001", "Alex", "Smith", "0123456789", "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA").getAddress());
    }

    @Test
    void rejectsInvalidAddressInConstructor() {
        assertThrows(IllegalArgumentException.class, () -> new Contact("ID001", "Alex", "Smith", "0123456789", null));
        assertThrows(IllegalArgumentException.class, () -> new Contact("ID001", "Alex", "Smith", "0123456789", "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA"));
    }

    @Test
    void updatesAddress() {
        Contact contact = validContact();
        contact.setAddress("456 Oak Avenue");
        assertEquals("456 Oak Avenue", contact.getAddress());
        contact.setAddress("AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA");
        assertEquals("AAAAAAAAAAAAAAAAAAAAAAAAAAAAAA", contact.getAddress());
        assertEquals("ID001", contact.getContactId());
    }

    @Test
    void rejectsInvalidAddressInSetter() {
        Contact contact = validContact();
        assertThrows(IllegalArgumentException.class, () -> contact.setAddress(null));
        assertThrows(IllegalArgumentException.class, () -> contact.setAddress("AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA"));
        assertEquals("123 Main Street", contact.getAddress());
    }

    @Test
    void contactIdIsImmutable() {
        assertThrows(NoSuchMethodException.class, () -> Contact.class.getMethod("setContactId", String.class));
        assertTrue(java.lang.reflect.Modifier.isFinal(assertDoesNotThrow(() -> Contact.class.getDeclaredField("contactId")).getModifiers()));
    }
}
