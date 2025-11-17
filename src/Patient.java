/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Admin
 */
public abstract class Patient extends Person {
    private int id;
    private String worker;
    private String dateOfVisit;

    public Patient() { super(); }

    public Patient(int id, String name, int age, String sex, String address, String contact, String worker, String dateOfVisit) {
        super(name, age, sex, address, contact);
        this.id = id; this.worker = worker; this.dateOfVisit = dateOfVisit;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getWorker() { return worker; }
    public void setWorker(String worker) { this.worker = worker; }
    public String getDateOfVisit() { return dateOfVisit; }
    public void setDateOfVisit(String dateOfVisit) { this.dateOfVisit = dateOfVisit; }

    @Override
    public String toString() {
        return "ID: " + id + "\n" + super.toString() +
               "\nDate of Visit: " + (dateOfVisit==null?"N/A":dateOfVisit) +
               "\nRecorded By: " + (worker==null?"N/A":worker);
    }

    public abstract String getSummary();
}
