package persons;


public class Donor extends Person {

    private String bloodType;
    private String phone;

    public Donor(String name, int age, String bloodType, String phone) {
        super(name, age);
        this.bloodType = bloodType;
        this.phone = phone;
    }

    public String getBloodType() { return bloodType; }
    public String getPhone() { return phone; }
}
