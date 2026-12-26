package AdressBook;

public class AddressBookMain {

    public static void main(String[] args) {

        // START: Display welcome message
        System.out.println("Welcome to Address Book Program");

        // UC1: Create a contact
        Contact contact = new Contact(
                "Rahul",
                "Patil",
                "Banashankari",
                "Bangalore",
                "Karnataka",
                "560085",
                "9876543210",
                "rahul@example.com"
        );

        System.out.println("\nContact Details:");
        System.out.println(contact);
    }
}