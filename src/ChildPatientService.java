/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author Admin
 */
public class ChildPatientService {
    private static final Scanner sc = new Scanner(System.in);

    public static ChildPatient createInteractive(String workerName) {
        ChildPatient c = new ChildPatient();
        c.setId(DataStore.getNextChildId()); // Auto-increment ID
        c.setWorker(workerName);

        System.out.print("Full Name: "); c.setName(sc.nextLine().trim());
        System.out.print("Age: "); c.setAge(Integer.parseInt(sc.nextLine().trim()));
        System.out.print("Sex: "); c.setSex(sc.nextLine().trim());
        System.out.print("Address: "); c.setAddress(sc.nextLine().trim());
        System.out.print("Contact: "); c.setContact(sc.nextLine().trim());
        System.out.print("Guardian Name: "); c.setGuardianName(sc.nextLine().trim());
        System.out.print("Height (cm): "); c.setHeightCm(Integer.parseInt(sc.nextLine().trim()));
        System.out.print("Weight (kg): "); c.setWeightKg(Integer.parseInt(sc.nextLine().trim()));
        System.out.print("Immunization Status: "); c.setImmunizationStatus(sc.nextLine().trim());
        System.out.print("Health Condition: "); c.setHealthCondition(sc.nextLine().trim());
        System.out.print("Date of Visit (YYYY-MM-DD): "); c.setDateOfVisit(sc.nextLine().trim());

        return c;
    }

    public static void save(ChildPatient c) {
        DataStore.addPatient(c);
        System.out.println(" Child patient saved (ID: " + c.getId() + ").");
    }
}
