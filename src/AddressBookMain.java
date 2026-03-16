import java.util.HashMap;
import java.util.Scanner;

public class AddressBookMain {

    public static void main(String[] args) {

        System.out.println("Welcome to Address Book Program");

        Scanner sc = new Scanner(System.in);
        HashMap<String, AddressBook> addressBooks = new HashMap<>();
        AddressBook currentAddressBook = null;

        while (true) {
            System.out.println("1. Create Address Book");
            System.out.println("2. Select Address Book");
            System.out.println("3. Add Contact");
            System.out.println("4. Edit Contact");
            System.out.println("5. Delete Contact");
            System.out.println("6. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    createAddressBook(sc, addressBooks);
                    break;
                case 2:
                    currentAddressBook = selectAddressBook(sc, addressBooks);
                    break;
                case 3:
                    if (currentAddressBook != null) {
                        addContact(sc, currentAddressBook);
                    } else {
                        System.out.println("No address book selected");
                    }
                    break;
                case 4:
                    if (currentAddressBook != null) {
                        editContact(sc, currentAddressBook);
                    } else {
                        System.out.println("No address book selected");
                    }
                    break;
                case 5:
                    if (currentAddressBook != null) {
                        deleteContact(sc, currentAddressBook);
                    } else {
                        System.out.println("No address book selected");
                    }
                    break;
                case 6:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid option");
            }
        }
    }

    private static void createAddressBook(Scanner sc, HashMap<String, AddressBook> addressBooks) {
        System.out.println("Enter Address Book Name");
        String name = sc.nextLine();
        if (addressBooks.containsKey(name)) {
            System.out.println("Address Book already exists");
        } else {
            addressBooks.put(name, new AddressBook());
            System.out.println("Address Book Created");
        }
    }

    private static AddressBook selectAddressBook(Scanner sc, HashMap<String, AddressBook> addressBooks) {
        System.out.println("Available Address Books:");
        for (String name : addressBooks.keySet()) {
            System.out.println(name);
        }
        System.out.println("Enter Address Book Name to select");
        String name = sc.nextLine();
        if (addressBooks.containsKey(name)) {
            System.out.println("Address Book Selected");
            return addressBooks.get(name);
        } else {
            System.out.println("Address Book not found");
            return null;
        }
    }

    private static void addContact(Scanner sc, AddressBook addressBook) {
        System.out.println("Enter First Name");
        String firstName = sc.nextLine();

        System.out.println("Enter Last Name");
        String lastName = sc.nextLine();

        System.out.println("Enter Address");
        String address = sc.nextLine();

        System.out.println("Enter City");
        String city = sc.nextLine();

        System.out.println("Enter State");
        String state = sc.nextLine();

        System.out.println("Enter Zip");
        int zip = sc.nextInt();
        sc.nextLine(); // consume newline

        System.out.println("Enter Phone");
        String phone = sc.nextLine();

        System.out.println("Enter Email");
        String email = sc.nextLine();

        Contact contact = new Contact(firstName, lastName, address, city, state, zip, phone, email);
        addressBook.addContact(contact);
    }

    private static void editContact(Scanner sc, AddressBook addressBook) {
        System.out.println("Enter First Name of contact to edit");
        String firstName = sc.nextLine();

        System.out.println("Enter Last Name of contact to edit");
        String lastName = sc.nextLine();

        System.out.println("Enter new Address");
        String address = sc.nextLine();

        System.out.println("Enter new City");
        String city = sc.nextLine();

        System.out.println("Enter new State");
        String state = sc.nextLine();

        System.out.println("Enter new Zip");
        int zip = sc.nextInt();
        sc.nextLine(); // consume newline

        System.out.println("Enter new Phone");
        String phone = sc.nextLine();

        System.out.println("Enter new Email");
        String email = sc.nextLine();

        addressBook.editContact(firstName, lastName, address, city, state, zip, phone, email);
    }

    private static void deleteContact(Scanner sc, AddressBook addressBook) {
        System.out.println("Enter First Name of contact to delete");
        String firstName = sc.nextLine();

        System.out.println("Enter Last Name of contact to delete");
        String lastName = sc.nextLine();

        addressBook.deleteContact(firstName, lastName);
    }
}