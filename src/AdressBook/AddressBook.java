package AdressBook;

import java.util.ArrayList;
import java.util.Scanner;

public class AddressBook {

    // UC2: Store all the contacts
    private ArrayList<Contact> contacts = new ArrayList<>();

    // UC2: Add new contact using console input
    public void addContact(Scanner sc) {

        System.out.print("Enter First Name: ");
        String firstName = sc.nextLine();

        System.out.print("Enter Last Name: ");
        String lastName = sc.nextLine();

        System.out.print("Enter Address: ");
        String address = sc.nextLine();

        System.out.print("Enter City: ");
        String city = sc.nextLine();

        System.out.print("Enter State: ");
        String state = sc.nextLine();

        System.out.print("Enter ZIP: ");
        String zip = sc.nextLine();

        System.out.print("Enter Phone Number: ");
        String phoneNumber = sc.nextLine();

        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        // UC1: Create a contact
        Contact contact = new Contact(firstName, lastName,
                address, city, state, zip, phoneNumber, email);

        // UC2: Add contact to the address book
        contacts.add(contact);

        System.out.println("\nContact added successfully!");
    }

    // UC2: Display all the contacts
    public void displayContacts() {

        if (contacts.isEmpty()) {
            System.out.println("No contacts available.");
            return;
        }

        System.out.println("\nContact Details:");

        for (Contact contact : contacts) {
            System.out.println(contact);
            System.out.println();
        }
    }
}