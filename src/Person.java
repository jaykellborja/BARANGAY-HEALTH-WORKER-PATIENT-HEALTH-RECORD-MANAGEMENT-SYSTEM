/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Admin
 */
public abstract class Person {
   private String name;
    private int age;
    private String sex;
    private String address;
    private String contact;

    public Person() {}

    public Person(String name, int age, String sex, String address, String contact) {
        this.name = name; this.age = age; this.sex = sex; this.address = address; this.contact = contact;
    }

    // getters/setters (encapsulation)
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public String getSex() { return sex; }
    public void setSex(String sex) { this.sex = sex; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getContact() { return contact; }
    public void setContact(String contact) { this.contact = contact; }

    public abstract String getSummary();

    @Override
    public String toString() {
        return "Name: " + (name==null?"N/A":name) +
               "\nAge: " + age +
               "\nSex: " + (sex==null?"N/A":sex) +
               "\nAddress: " + (address==null?"N/A":address) +
               "\nContact: " + (contact==null?"N/A":contact);
    }
}
