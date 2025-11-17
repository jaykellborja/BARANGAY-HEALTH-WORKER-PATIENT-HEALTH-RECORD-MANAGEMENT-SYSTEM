/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Admin
 */
public class Worker extends Person {
    private String username;
    private String password;
    private boolean approved;
    private int workerId;

    public Worker() { super(); }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public boolean isApproved() { return approved; }
    public void setApproved(boolean approved) { this.approved = approved; }
    public int getWorkerId() { return workerId; }
    public void setWorkerId(int workerId) { this.workerId = workerId; }

    @Override
    public String getSummary() {
        return "Worker: " + getName() + " | Username: " + (username==null?"N/A":username) + " | Status: " + (approved?"Approved":"Pending") + " | ID: " + workerId;
    }
}
