/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author Admin
 */
public class Menu {
    private static final Scanner sc = new Scanner(System.in);

    public static void showMenu() {
        System.out.println("=======================================================");
        System.out.println("BARANGAY HEALTH WORKER PATIENT RECORD MANAGEMENT SYSTEM");
        System.out.println("=======================================================\n");
        System.out.println("Starting application... (press numbers to navigate menus)\n");
        while (true) {
            System.out.println("\n------------------ MAIN MENU ------------------");
            System.out.println("[1] Admin Login");
            System.out.println("[2] Worker Login");
            System.out.println("[3] Register Worker");
            System.out.println("[0] Exit");
            System.out.print("Enter choice: ");
            String ch = sc.nextLine().trim();

            switch (ch) {
                case "1":
                    System.out.println("\n--- ADMIN LOGIN ---");
                    AdminService.loginAndRun();
                    break;
                case "2":
                    System.out.println("\n--- WORKER LOGIN ---");
                    Worker w = WorkerService.loginInteractive();
                    if (w != null) workerMenu(w);
                    break;
                case "3":
                    System.out.println("\n--- WORKER REGISTRATION ---");
                    WorkerService.registerInteractive();
                    break;
                case "0":
                    System.out.println("Exiting... Goodbye!");
                    System.out.println("\nApplication closed. Thank you!");
                    
                    return;
                default:
                    System.out.println("⚠ Invalid choice. Please try again.");
            }
        }
    }

    private static void workerMenu(Worker w) {
        while (true) {
            System.out.println("\n----- WORKER MENU (Logged in as: " + w.getName() + ") -----");
            System.out.println("[1] Add Child Patient");
            System.out.println("[2] Add Adult Patient");
            System.out.println("[3] View All Patients");
            System.out.println("[4] Search Patient by ID");
            System.out.println("[5] Update Patient");
            System.out.println("[6] Delete Patient");
            System.out.println("[7] Generate Adult Patient Report");
            System.out.println("[8] Generate Children Patient Report");
            System.out.println("[0] Logout");
            System.out.print("Enter choice: ");
            String ch = sc.nextLine().trim();

            switch (ch) {
                case "1": PatientFacadeService.addChild(w.getName()); break;
                case "2": PatientFacadeService.addAdult(w.getName()); break;
                case "3": PatientFacadeService.viewAllPatients(); break;
                case "4": PatientFacadeService.searchById(); break;
                case "5": PatientFacadeService.updatePatient(); break;
                case "6": PatientFacadeService.deletePatient(); break;
                case "7": ReportService.runAdultReport(); break;  
                case "8": ReportService.runChildReport(); break;   // Child-only report
                case "0": System.out.println("Logging out..."); return; // Adult-only report
                default: System.out.println("⚠ Invalid choice. Please try again.");
            }
        }
    }
}
