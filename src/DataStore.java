/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Admin
 */
public class DataStore {
   public static Worker[] workers = new Worker[50];
    public static int workerCount = 0;

    public static Patient[] patients = new Patient[200];
    public static int patientCount = 0;

    public static int nextWorkerId = 2500;
    public static int nextAdultId = 2000;
    public static int nextChildId = 1000;

    public static String adminUser = "admin";
    public static String adminPass = "1234";

    public static int getNextWorkerId() { return nextWorkerId++; }
    public static int getNextAdultId() { return nextAdultId++; }
    public static int getNextChildId() { return nextChildId++; }

    public static void addWorker(Worker w) {
        if (workerCount < workers.length) {
            workers[workerCount++] = w;
        }
    }

    public static Worker findWorkerById(int id) {
        for (int i = 0; i < workerCount; i++) {
            if (workers[i] != null && workers[i].getWorkerId() == id) return workers[i];
        }
        return null;
    }

    public static Worker findWorkerByUsername(String username) {
        for (int i = 0; i < workerCount; i++) {
            if (workers[i] != null && workers[i].getUsername().equals(username)) return workers[i];
        }
        return null;
    }

    public static void addPatient(Patient p) {
        if (patientCount < patients.length) {
            patients[patientCount++] = p;
        }
    }

    public static Patient findPatientById(int id) {
        for (int i = 0; i < patientCount; i++) {
            if (patients[i] != null && patients[i].getId() == id) return patients[i];
        }
        return null;
    }

    public static String getAdminUser() { return adminUser; }
    public static String getAdminPass() { return adminPass; }
}

