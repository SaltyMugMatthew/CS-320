/** A contact with an immutable identifier and validated mutable fields. */
public class Contact {
    private final String contactId;
    private String firstName;
    private String lastName;
    private String phone;
    private String address;

    public Contact(String contactId, String firstName, String lastName,
                   String phone, String address) {
        this.contactId = validateLength(contactId, 10, "Contact ID");
        setFirstName(firstName);
        setLastName(lastName);
        setPhone(phone);
        setAddress(address);
    }

    private static String validateLength(String value, int max, String field) {
        if (value == null || value.length() > max) {
            throw new IllegalArgumentException(field + " must not be null or exceed " + max + " characters.");
        }
        return value;
    }

    public String getContactId() { return contactId; }

    public String getFirstName() { return firstName; }

    public void setFirstName(String firstName) {
        this.firstName = validateLength(firstName, 10, "FirstName");
    }

    public String getLastName() { return lastName; }

    public void setLastName(String lastName) {
        this.lastName = validateLength(lastName, 10, "LastName");
    }

    public String getPhone() { return phone; }

    public void setPhone(String phone) {
        if (phone == null || !phone.matches("[0-9]{10}")) {
            throw new IllegalArgumentException("Phone must contain exactly 10 digits.");
        }
        this.phone = phone;
    }

    public String getAddress() { return address; }

    public void setAddress(String address) {
        this.address = validateLength(address, 30, "Address");
    }
}
