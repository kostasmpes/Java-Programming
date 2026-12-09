//ΚΩΝΣΤΑΝΤΙΝΟΣ ΜΑΥΡΟΔΗΣ(321/2016107)
//ΑΣΚΗΣΗ 2
public class RegisteredUser extends User{
    private String name;
    private String surname;
    private String address;
    private int age;
    private String creditCard;

    public RegisteredUser(String username, String password, String name, String surname, String address, int age, String creditCard) {
        super(username, password);
        this.name = name;
        this.surname = surname;
        this.address = address;
        this.age = age;
        this.creditCard = creditCard;
    }

    public String getName() {
        return name;
    }

  
    
}
