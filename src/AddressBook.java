import java.util.ArrayList;

public class AddressBook {

    ArrayList<Contact> contacts = new ArrayList<>();

    public void addContact(Contact contact){

        contacts.add(contact);
        System.out.println("Contact Added Successfully");

    }
    public void editContact(String name,String newCity){

        for(Contact contact:contacts){

            if(contact.firstName.equals(name)){
                contact.city=newCity;
                System.out.println("Contact Updated");
            }

        }

    }
    public void deleteContact(String name){

        contacts.removeIf(contact -> contact.firstName.equals(name));

        System.out.println("Contact Deleted");

    }

}