/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Scanner;
/**
 *
 * @author Admin
 */
public class WorkerService {
    private static final Scanner sc = new Scanner(System.in);

    public static void registerInteractive() {
        System.out.print("Full Name: "); String name = sc.nextLine().trim();
        System.out.print("Username: "); String username = sc.nextLine().trim();
        System.out.print("Password: "); String password = sc.nextLine().trim();

        if (name.isEmpty() || username.isEmpty() || password.isEmpty()) {
            System.out.println(" All fields required."); return;
        }
        if (DataStore.findWorkerByUsername(username) != null) {
            System.out.println(" Username already taken."); return;
        }

        Worker w = new Worker();
        w.setWorkerId(DataStore.getNextWorkerId()); // Auto-increment ID
        w.setName(name);
        w.setUsername(username);
        w.setPassword(password);
        w.setApproved(false);

        DataStore.addWorker(w);
        System.out.println(" Registration submitted. Awaiting admin approval. Worker ID: " + w.getWorkerId());
    }

    public static Worker loginInteractive() {
        System.out.print("Worker ID: "); int id = Integer.parseInt(sc.nextLine().trim());
        System.out.print("Username: "); String username = sc.nextLine().trim();
        System.out.print("Password: "); String password = sc.nextLine().trim();

        Worker w = DataStore.findWorkerById(id);
        if (w == null) {
            System.out.println(" Worker ID not found."); return null;
        }
        if (!w.getUsername().equals(username) || !w.getPassword().equals(password)) {
            System.out.println(" Invalid credentials."); return null;
        }
        if (!w.isApproved()) {
            System.out.println(" Account pending admin approval."); return null;
        }
        System.out.println(" Login successful. Welcome, " + w.getName() + "!");
        return w;
    }
}
