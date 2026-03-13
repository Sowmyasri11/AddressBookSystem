public class Contact {

    private String firstName;
    private String lastName;
    private String address;
    private String city;
    private String state;
    private int zip;
    private String phone;
    private String email;

    public Contact(String firstName,String lastName,String address,
                   String city,String state,int zip,String phone,String email){

        this.firstName=firstName;
        this.lastName=lastName;
        this.address=address;
        this.city=city;
        this.state=state;
        this.zip=zip;
        this.phone=phone;
        this.email=email;
    }

    public void display(){

        System.out.println(firstName+" "+lastName+" "+address+" "+city+" "+state+" "+zip+" "+phone+" "+email);

    }
}