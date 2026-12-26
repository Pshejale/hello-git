package AddressBook;

import java.util.Scanner;
import java.util.HashMap;

public class AddressBookMain {

    // UC6: Maintain multiple Address Books using HashMap
    private static final HashMap<String, AddressBook> addressBooks =
            new HashMap<>();

    public static void main(String[] args) {

        // START: Display welcome message
        System.out.println("Welcome to Address Book Program");

        Scanner sc = new Scanner(System.in);

        // UC6: Display main menu for multiple Address Books
        while (true) {

            System.out.println("\n===== Address Book System =====");
            System.out.println("1. Create New Address Book");
            System.out.println("2. Select Address Book");
            System.out.println("3. Display All Address Books");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addAddressBook(sc);
                    break;

                case 2:
                    selectAddressBook(sc);
                    break;

                case 3:
                    displayAddressBooks();
                    break;

                case 4:
                    System.out.println("Exiting Address Book");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    // UC6: Create a new Address Book with a unique name
    public static void addAddressBook(Scanner sc) {

        System.out.print("Enter Address Book Name: ");
        String bookName = sc.nextLine().trim();

        if (bookName.isEmpty()) {
            System.out.println("Address Book name cannot be empty.");
            return;
        }

        // UC6: Check for duplicate Address Book names
        if (addressBooks.containsKey(bookName)) {
            System.out.println("Address Book already exists.");
            return;
        }

        // UC2: Create address book object
        AddressBook addressBook = new AddressBook();

        // UC6: Store Address Book name and object in HashMap
        addressBooks.put(bookName, addressBook);

        System.out.println("Address Book created successfully!");
    }

    // UC6: Select an existing Address Book
    public static void selectAddressBook(Scanner sc) {

        if (addressBooks.isEmpty()) {
            System.out.println("No Address Books available.");
            return;
        }

        displayAddressBooks();

        System.out.print("Enter Address Book Name: ");
        String bookName = sc.nextLine().trim();

        if (!addressBooks.containsKey(bookName)) {
            System.out.println("Address Book not found.");
            return;
        }

        AddressBook addressBook = addressBooks.get(bookName);

        manageAddressBook(sc, addressBook, bookName);
    }

    // UC6: Display all available Address Books
    public static void displayAddressBooks() {

        if (addressBooks.isEmpty()) {
            System.out.println("No Address Books available.");
            return;
        }

        System.out.println("\nAvailable Address Books:");

        for (String bookName : addressBooks.keySet()) {
            System.out.println(bookName);
        }
    }

    // UC6: Manage contacts inside the selected Address Book
    public static void manageAddressBook(Scanner sc,
                                         AddressBook addressBook,
                                         String bookName) {

        // UC2: Display menu to the user
        while (true) {

            System.out.println("\n===== Address Book: " + bookName + " =====");
            System.out.println("1. Add Contact");
            System.out.println("2. Display Contacts");
            System.out.println("3. Edit Contact");
            System.out.println("4. Delete Contact");
            System.out.println("5. Back to Main Menu");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addressBook.addContact(sc);
                    break;

                case 2:
                    addressBook.displayContacts();
                    break;

                // UC3: Edit existing contact
                case 3:
                    addressBook.editContact(sc);
                    break;

                // UC4: Delete existing contact
                case 4:
                    addressBook.deleteContact(sc);
                    break;

                case 5:
                    System.out.println("Returning to Main Menu");
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}