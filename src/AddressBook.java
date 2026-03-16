import java.util.ArrayList;

public class AddressBook {

    ArrayList<Contact> contacts = new ArrayList<>();

    public void addContact(Contact contact){

        contacts.add(contact);
        System.out.println("Contact Added Successfully");

    }
    public void editContact(String firstName, String lastName, String address, String city, String state, int zip, String phone, String email){

        for(Contact contact:contacts){

            if(contact.firstName.equals(firstName) && contact.lastName.equals(lastName)){
                contact.address = address;
                contact.city = city;
                contact.state = state;
                contact.zip = zip;
                contact.phone = phone;
                contact.email = email;
                System.out.println("Contact Updated");
                return;
            }

        }
        System.out.println("Contact not found");
    }
    public void deleteContact(String firstName, String lastName){

        contacts.removeIf(contact -> contact.firstName.equals(firstName) && contact.lastName.equals(lastName));

        System.out.println("Contact Deleted");

    }

}