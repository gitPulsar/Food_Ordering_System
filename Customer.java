/**
 * Customer profile (Member 4).
 * Validates all data so an invalid customer can never be created.
 */
public class Customer {
    private final String customerId;
    private String name;
    private String phone;
    private String defaultAddress;

    public Customer(String id, String name, String phone, String addr) throws InvalidInputException {
        if (id == null || id.trim().isEmpty()) {
            throw new InvalidInputException("Customer ID cannot be empty.");
        }
        this.customerId = id;
        setName(name);
        setPhone(phone);
        setDefaultAddress(addr);
    }

    public String getCustomerId() { return customerId; }
    public String getName() { return name; }
    public String getPhone() { return phone; }
    public String getDefaultAddress() { return defaultAddress; }

    public void setName(String name) throws InvalidInputException {
        if (name == null || name.trim().isEmpty()) {
            throw new InvalidInputException("Name cannot be empty.");
        }
        this.name = name.trim();
    }

    public void setPhone(String phone) throws InvalidInputException {
        // Bangladeshi mobile number format: 01XXXXXXXXX (11 digits, 2nd-digit group 3-9)
        if (phone == null || !phone.matches("^01[3-9]\\d{8}$")) {
            throw new InvalidInputException(
                "Invalid phone number. Use Bangladeshi format, e.g. 01712345678.");
        }
        this.phone = phone;
    }

    public void setDefaultAddress(String addr) throws InvalidInputException {
        if (addr == null || addr.trim().isEmpty()) {
            throw new InvalidInputException("Address cannot be empty.");
        }
        this.defaultAddress = addr.trim();
    }

    /** Overload 1: update the phone number only. */
    public void updateContact(String phone) throws InvalidInputException {
        setPhone(phone);
    }

    /** Overload 2: update phone number and default address together. */
    public void updateContact(String phone, String addr) throws InvalidInputException {
        // Validate both first so we never end up with a half-updated profile
        String oldPhone = this.phone;
        setPhone(phone);
        try {
            setDefaultAddress(addr);
        } catch (InvalidInputException e) {
            this.phone = oldPhone; // roll back
            throw e;
        }
    }

    @Override
    public String toString() {
        return customerId + " | " + name + " | " + phone + " | " + defaultAddress;
    }
}
