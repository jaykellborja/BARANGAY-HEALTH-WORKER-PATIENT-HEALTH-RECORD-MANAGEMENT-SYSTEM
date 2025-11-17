/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author Admin
 */
public class AdultPatientService {
   private static final Scanner sc = new Scanner(System.in);

    public static AdultPatient createInteractive(String workerName) {
        AdultPatient a = new AdultPatient();
        a.setId(DataStore.getNextAdultId()); // Auto-increment ID
        a.setWorker(workerName);

        System.out.print("Full Name: "); a.setName(sc.nextLine().trim());
        System.out.print("Age: "); a.setAge(Integer.parseInt(sc.nextLine().trim()));
        System.out.print("Sex: "); a.setSex(sc.nextLine().trim());
        System.out.print("Address: "); a.setAddress(sc.nextLine().trim());
        System.out.print("Contact: "); a.setContact(sc.nextLine().trim());
        System.out.print("Height (cm): "); a.setHeightCm(Integer.parseInt(sc.nextLine().trim()));
        System.out.print("Weight (kg): "); a.setWeightKg(Integer.parseInt(sc.nextLine().trim()));
        System.out.print("Blood Pressure: "); a.setBloodPressure(sc.nextLine().trim());
        System.out.print("Temperature: "); a.setTemperature(sc.nextLine().trim());
        System.out.print("Maintenance Medicine: "); a.setMaintenanceMedicine(sc.nextLine().trim());
        System.out.print("Health Condition: "); a.setHealthCondition(sc.nextLine().trim());
        System.out.print("Diagnosis: "); a.setDiagnosis(sc.nextLine().trim());
        System.out.print("Prescribed Medicine: "); a.setPrescribedMedicine(sc.nextLine().trim());
        System.out.print("Date of Visit (YYYY-MM-DD): "); a.setDateOfVisit(sc.nextLine().trim());

        return a;
    }

    public static void save(AdultPatient a) {
        DataStore.addPatient(a);
        System.out.println(" Adult patient saved (ID: " + a.getId() + ").");
    }
}
