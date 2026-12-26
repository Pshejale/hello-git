package AddressBook;

import java.util.ArrayList;
import java.util.Scanner;

public class AddressBook {

    // UC2: Store all the contacts
    // UC5: Maintain multiple contacts using Collection class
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

    // UC3: Edit existing contact using person's name
    public void editContact(Scanner sc) {

        System.out.print("Enter First Name to edit: ");
        String firstName = sc.nextLine();

        System.out.print("Enter Last Name to edit: ");
        String lastName = sc.nextLine();

        // UC3: Search for the contact
        for (Contact contact : contacts) {

            if (contact.getFirstName().equalsIgnoreCase(firstName)
                    && contact.getLastName().equalsIgnoreCase(lastName)) {

                System.out.println("\nContact found!");
                System.out.println(contact);

                // UC3: Update contact details
                System.out.print("\nEnter New Address: ");
                contact.setAddress(sc.nextLine());

                System.out.print("Enter New City: ");
                contact.setCity(sc.nextLine());

                System.out.print("Enter New State: ");
                contact.setState(sc.nextLine());

                System.out.print("Enter New ZIP: ");
                contact.setZip(sc.nextLine());

                System.out.print("Enter New Phone Number: ");
                contact.setPhoneNumber(sc.nextLine());

                System.out.print("Enter New Email: ");
                contact.setEmail(sc.nextLine());

                System.out.println("\nContact updated successfully!");
                return;
            }
        }

        System.out.println("Contact not found.");
    }

    // UC4: Delete existing contact using person's name
    public void deleteContact(Scanner sc) {

        System.out.print("Enter First Name to delete: ");
        String firstName = sc.nextLine();

        System.out.print("Enter Last Name to delete: ");
        String lastName = sc.nextLine();

        // UC4: Search and remove the matching contact
        for (int i = 0; i < contacts.size(); i++) {

            Contact contact = contacts.get(i);

            if (contact.getFirstName().equalsIgnoreCase(firstName)
                    && contact.getLastName().equalsIgnoreCase(lastName)) {

                contacts.remove(i);

                System.out.println("\nContact deleted successfully!");
                return;
            }
        }

        System.out.println("Contact not found.");
    }
}