package persons;


public class Patient extends Person {

    private String bloodType;
    private int neededUnits;

    public Patient(String name, int age, String bloodType, int neededUnits) {
        super(name, age);
        this.bloodType = bloodType;
        this.neededUnits = neededUnits;
    }

    public String getBloodType() { return bloodType; }
    public int getNeededUnits() { return neededUnits; }
}
