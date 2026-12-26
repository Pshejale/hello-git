package AdressBook;

public class Contact {

    // UC1: Contact person details
    private String firstName;
    private String lastName;
    private String address;
    private String city;
    private String state;
    private String zip;
    private String phoneNumber;
    private String email;

    // Constructor
    public Contact(String firstName, String lastName,
                   String address, String city, String state,
                   String zip, String phoneNumber, String email) {

        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.city = city;
        this.state = state;
        this.zip = zip;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    // UC1: Display contact details
    @Override
    public String toString() {
        return "First Name: " + firstName
                + "\nLast Name: " + lastName
                + "\nAddress: " + address
                + "\nCity: " + city
                + "\nState: " + state
                + "\nZIP: " + zip
                + "\nPhone Number: " + phoneNumber
                + "\nEmail: " + email;
    }
}