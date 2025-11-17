/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author Admin
 */
public class AdminService {
  private static final Scanner sc = new Scanner(System.in);

    public static void loginAndRun() {
        System.out.print("Admin Username: ");
        String u = sc.nextLine().trim();
        System.out.print("Admin Password: ");
        String p = sc.nextLine().trim();

        if (!u.equals(DataStore.getAdminUser()) || !p.equals(DataStore.getAdminPass())) {
            System.out.println(" Invalid admin credentials."); return;
        }
        System.out.println(" Admin logged in.");
        adminMenu();
    }

    private static void adminMenu() {
        while (true) {
            System.out.println("\n--- ADMIN MENU ---");
            System.out.println("[1] View Pending Workers");
            System.out.println("[2] View All Workers");
            System.out.println("[3] Approve Worker");
            System.out.println("[4] Delete Worker");
            System.out.println("[0] Logout");
            System.out.print("Enter choice: ");
            String ch = sc.nextLine().trim();
            switch (ch) {
                case "1": viewWorkers(false); break;
                case "2": viewWorkers(true); break;
                case "3": approveWorker(); break;
                case "4": deleteWorker(); break;
                case "0": System.out.println("Logging out..."); return;
                default: System.out.println("Invalid choice.");
            }
        }
    }

    private static void viewWorkers(boolean showAll) {
    System.out.println("\n--- " + (showAll ? "ALL WORKERS" : "PENDING WORKERS") + " ---");
    System.out.printf("%-8s %-20s %-15s %-10s%n", "WorkerID", "Name", "Username", "Status");
    boolean found = false;
    for (int i = 0; i < DataStore.workerCount; i++) {
        Worker w = DataStore.workers[i];
        if (w == null) continue;
        if (!showAll && w.isApproved()) continue;
        System.out.printf("%-8d %-20s %-15s %-10s%n", w.getWorkerId(), w.getName(), w.getUsername(), w.isApproved() ? "Approved" : "Pending");
        found = true;
    }
    if (!found) System.out.println("⚠ No workers found.");
}

private static void approveWorker() {
    viewWorkers(false);
    System.out.print("Enter Worker ID to approve: ");
    try {
        int id = Integer.parseInt(sc.nextLine().trim());
        Worker w = DataStore.findWorkerById(id);
        if (w == null) {
            System.out.println(" No such worker.");
            return;
        }
        if (w.isApproved()) {
            System.out.println(" Worker already approved.");
            return;
        }
        System.out.print("[A]Approve, [D]Delete, [C] Cancel? [A/D/C]: ");
        String choice = sc.nextLine().trim().toUpperCase();
        if (choice.equals("A")) {
            w.setApproved(true);
            System.out.println(" " + w.getName() + " approved (Worker ID " + w.getWorkerId() + ").");
        } else if (choice.equals("D")) {
            removeWorkerById(id);
            System.out.println(" Worker deleted.");
        } else {
            System.out.println("Cancelled.");
        }
    } catch (NumberFormatException e) {
        System.out.println(" Invalid input.");
    }
}

private static void deleteWorker() {
    viewWorkers(true);
    System.out.print("Enter Worker ID to delete: ");
    try {
        int id = Integer.parseInt(sc.nextLine().trim());
        Worker w = DataStore.findWorkerById(id);
        if (w == null) {
            System.out.println(" Worker not found.");
            return;
        }
        removeWorkerById(id);
        System.out.println(" Worker deleted successfully.");
    } catch (NumberFormatException e) {
        System.out.println(" Invalid input.");
    }
}

private static void removeWorkerById(int workerId) {
    for (int i = 0; i < DataStore.workerCount; i++) {
        Worker w = DataStore.workers[i];
        if (w != null && w.getWorkerId() == workerId) {
            for (int j = i; j < DataStore.workerCount - 1; j++) {
                DataStore.workers[j] = DataStore.workers[j + 1];
            }
            DataStore.workers[--DataStore.workerCount] = null;
            return;
        }
    }
}
}

