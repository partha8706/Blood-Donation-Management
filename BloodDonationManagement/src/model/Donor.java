
package model;

public class Donor extends Person {

    private String donorId;
    private int age;
    private String bloodGroup;
    private String city;

    public Donor(String donorId, String name, int age,
                 String phone, String email,
                 String bloodGroup, String city) {

        super(name, phone, email);

        this.donorId = donorId;
        this.age = age;
        this.bloodGroup = bloodGroup;
        this.city = city;
    }

    public String getDonorId() {
        return donorId;
    }

    public int getAge() {
        return age;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public String getCity() {
        return city;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup = bloodGroup;
    }

    public void setCity(String city) {
        this.city = city;
    }

    @Override
    public void displayDetails() {

        System.out.println("Donor ID: " + donorId);
        System.out.println("Name: " + getName());
        System.out.println("Age: " + age);
        System.out.println("Phone: " + getPhone());
        System.out.println("Email: " + getEmail());
        System.out.println("Blood Group: " + bloodGroup);
        System.out.println("City: " + city);
    }
}
