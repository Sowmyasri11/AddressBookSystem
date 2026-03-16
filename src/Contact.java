public class Contact {

    public String firstName;
    public String lastName;
    public String address;
    public String city;
    public String state;
    public int zip;
    public String phone;
    public String email;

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