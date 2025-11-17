/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author Admin
 */
public class PatientFacadeService {
   private static final Scanner sc = new Scanner(System.in);

    public static void addAdult(String workerName) {
        AdultPatient a = AdultPatientService.createInteractive(workerName);
        if (a == null) return;
        System.out.print("Save this adult patient? [Y/N]: ");
        String c = sc.nextLine().trim().toUpperCase();
        if (c.equals("Y")) {
            AdultPatientService.save(a);
            System.out.println(" Adult patient saved with ID: " + a.getId());
        } else {
            System.out.println("Cancelled. Patient not saved.");
        }
    }

    public static void addChild(String workerName) {
        ChildPatient c = ChildPatientService.createInteractive(workerName);
        if (c == null) return;
        System.out.print("Save this child patient? [Y/N]: ");
        String confirm = sc.nextLine().trim().toUpperCase();
        if (confirm.equals("Y")) {
            ChildPatientService.save(c);
            System.out.println(" Child patient saved with ID: " + c.getId());
        } else {
            System.out.println("Cancelled. Patient not saved.");
        }
    }
    public static void searchById() {
    System.out.print("Enter Patient ID to search: ");
    try {
        int id = Integer.parseInt(sc.nextLine().trim());
        Patient p = DataStore.findPatientById(id);
        if (p == null) System.out.println(" No patient found with ID " + id);
        else System.out.println(p.toString());
    } catch (NumberFormatException e) {
        System.out.println("⚠ Invalid ID input.");
    }
}

public static void updatePatient() {
    System.out.print("Enter Patient ID to update: ");
    try {
        int id = Integer.parseInt(sc.nextLine().trim());
        Patient p = DataStore.findPatientById(id);
        if (p == null) { System.out.println(" Patient not found."); return; }
        System.out.println("Editing: " + p.getSummary());

        System.out.print("New Address (blank to keep): ");
        String addr = sc.nextLine().trim();
        if (!addr.isEmpty()) p.setAddress(addr);

        System.out.print("New Contact (blank to keep): ");
        String cont = sc.nextLine().trim();
        if (!cont.isEmpty()) p.setContact(cont);

        if (p instanceof AdultPatient) {
            AdultPatient a = (AdultPatient)p;
            System.out.print("New Diagnosis (blank to keep): ");
            String d = sc.nextLine().trim();
            if (!d.isEmpty()) a.setDiagnosis(d);
        } else if (p instanceof ChildPatient) {
            ChildPatient c = (ChildPatient)p;
            System.out.print("New Guardian (blank to keep): ");
            String g = sc.nextLine().trim();
            if (!g.isEmpty()) c.setGuardianName(g);
        }
        System.out.println(" Patient updated.");
    } catch (NumberFormatException e) {
        System.out.println(" Invalid ID input.");
    }
}

public static void deletePatient() {
    System.out.print("Enter Patient ID to delete: ");
    try {
        int id = Integer.parseInt(sc.nextLine().trim());
        for (int i = 0; i < DataStore.patientCount; i++) {
            Patient p = DataStore.patients[i];
            if (p != null && p.getId() == id) {
                System.out.println("Found: " + p.getSummary());
                System.out.print("Confirm delete? [Y/N]: ");
                String conf = sc.nextLine().trim().toUpperCase();
                if (conf.equals("Y")) {
                    for (int j = i; j < DataStore.patientCount - 1; j++)
                        DataStore.patients[j] = DataStore.patients[j + 1];
                    DataStore.patients[DataStore.patientCount - 1] = null;
                    DataStore.patientCount--;
                    System.out.println(" Patient deleted.");
                } else {
                    System.out.println("Cancelled.");
                }
                return;
                        
            }
        }
        System.out.println(" Patient not found.");
    } catch (NumberFormatException e) {
        System.out.println("Invalid ID input.");
    }
}
    public static void viewAllPatients() {
        System.out.println("\n===== ALL PATIENTS =====");

        // Adults
        boolean hasAdult = false;
        for (int i = 0; i < DataStore.patientCount; i++) {
            if (DataStore.patients[i] instanceof AdultPatient) { hasAdult = true; break; }
        }
        if (hasAdult) {
            System.out.println("\n--- ADULT PATIENTS ---");
            System.out.printf("%-6s %-20s %-4s %-6s %-20s %-12s %-4s %-4s %-8s %-6s %-12s %-12s %-12s %-12s %-12s%n",
                    "ID","Name","Age","Sex","Address","Contact","Ht","Wt","BP","Temp","Maintenance","Health","Diagnosis","Medicine","Date");
            for (int i = 0; i < DataStore.patientCount; i++) {
                Patient p = DataStore.patients[i];
                if (p instanceof AdultPatient) {
                    AdultPatient a = (AdultPatient)p;
                    System.out.printf("%-6d %-20s %-4d %-6s %-20s %-12s %-4s %-4s %-8s %-6s %-12s %-12s %-12s %-12s %-12s%n",
                            a.getId(),
                            truncate(a.getName(),20),
                            a.getAge(),
                            safe(a.getSex()),
                            truncate(a.getAddress(),20),
                            truncate(a.getContact(),12),
                            a.getHeightCm()==0?"-":String.valueOf(a.getHeightCm()),
                            a.getWeightKg()==0?"-":String.valueOf(a.getWeightKg()),
                            safe(a.getBloodPressure()),
                            safe(a.getTemperature()),
                            truncate(a.getMaintenanceMedicine(),12),
                            truncate(a.getHealthCondition(),12),
                            truncate(a.getDiagnosis(),12),
                            truncate(a.getPrescribedMedicine(),12),
                            truncate(a.getDateOfVisit(),12)
                    );
                }
            }
        } else {
            System.out.println("No adult patient records.");
        }

        // Children
        boolean hasChild = false;
        for (int i = 0; i < DataStore.patientCount; i++) {
            if (DataStore.patients[i] instanceof ChildPatient) { hasChild = true; break; }
        }
        if (hasChild) {
            System.out.println("\n--- CHILD PATIENTS ---");
            System.out.printf("%-6s %-20s %-4s %-6s %-20s %-12s %-18s %-4s %-4s %-12s %-12s %-12s%n",
                    "ID","Name","Age","Sex","Address","Contact","Guardian","Ht","Wt","Immunization","Health","Date");
            for (int i = 0; i < DataStore.patientCount; i++) {
                Patient p = DataStore.patients[i];
                if (p instanceof ChildPatient) {
                    ChildPatient c = (ChildPatient)p;
                    System.out.printf("%-6d %-20s %-4d %-6s %-20s %-12s %-18s %-4s %-4s %-12s %-12s %-12s%n",
                            c.getId(),
                            truncate(c.getName(),20),
                            c.getAge(),
                            safe(c.getSex()),
                            truncate(c.getAddress(),20),
                            truncate(c.getContact(),12),
                            truncate(c.getGuardianName(),18),
                            c.getHeightCm()==0?"-":String.valueOf(c.getHeightCm()),
                            c.getWeightKg()==0?"-":String.valueOf(c.getWeightKg()),
                            truncate(c.getImmunizationStatus(),12),
                            truncate(c.getHealthCondition(),12),
                            truncate(c.getDateOfVisit(),12)
                    );
                }
            }
        } else {
            System.out.println("No child patient records.");
        }
        System.out.println();
    }

    // Helpers
    private static String safe(String s) { return s == null || s.isBlank() ? "-" : s; }
    private static String truncate(String s, int max) {
        if (s == null) return "-";
        return s.length() <= max ? s : s.substring(0, max-1) + "…";
    }
}
