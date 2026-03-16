import java.util.Scanner;

public class AddressBookMain {

    public static void main(String[] args) {

        System.out.println("Welcome to Address Book Program");

        Scanner sc = new Scanner(System.in);
        AddressBook addressBook = new AddressBook();

        while (true) {
            System.out.println("1. Add Contact");
            System.out.println("2. Edit Contact");
            System.out.println("3. Delete Contact");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    addContact(sc, addressBook);
                    break;
                case 2:
                    editContact(sc, addressBook);
                    break;
                case 3:
                    deleteContact(sc, addressBook);
                    break;
                case 4:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Invalid option");
            }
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