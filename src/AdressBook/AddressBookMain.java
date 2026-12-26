package AdressBook;

import java.util.Scanner;

public class AddressBookMain {

    public static void main(String[] args) {

        // START: Display welcome message
        System.out.println("Welcome to Address Book Program");

        Scanner sc = new Scanner(System.in);

        // UC2: Create address book object
        AddressBook addressBook = new AddressBook();

        // UC2: Display menu to the user
        while (true) {

            System.out.println("\n1. Add Contact");
            System.out.println("2. Display Contacts");
            System.out.println("3. Edit Contact");
            System.out.println("4. Exit");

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

                case 4:
                    System.out.println("Exiting Address Book");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}