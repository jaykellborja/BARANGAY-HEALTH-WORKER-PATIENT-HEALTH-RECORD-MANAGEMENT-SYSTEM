/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Admin
 */
public class AdultPatient extends Patient {
    private int heightCm;
    private int weightKg;
    private String bloodPressure;
    private String temperature;
    private String maintenanceMedicine;
    private String healthCondition;
    private String diagnosis;
    private String prescribedMedicine;

    public AdultPatient() { super(); }

    public int getHeightCm() { return heightCm; }
    public void setHeightCm(int heightCm) { this.heightCm = heightCm; }
    public int getWeightKg() { return weightKg; }
    public void setWeightKg(int weightKg) { this.weightKg = weightKg; }
    public String getBloodPressure() { return bloodPressure; }
    public void setBloodPressure(String bloodPressure) { this.bloodPressure = bloodPressure; }
    public String getTemperature() { return temperature; }
    public void setTemperature(String temperature) { this.temperature = temperature; }
    public String getMaintenanceMedicine() { return maintenanceMedicine; }
    public void setMaintenanceMedicine(String maintenanceMedicine) { this.maintenanceMedicine = maintenanceMedicine; }
    public String getHealthCondition() { return healthCondition; }
    public void setHealthCondition(String healthCondition) { this.healthCondition = healthCondition; }
    public String getDiagnosis() { return diagnosis; }
    public void setDiagnosis(String diagnosis) { this.diagnosis = diagnosis; }
    public String getPrescribedMedicine() { return prescribedMedicine; }
    public void setPrescribedMedicine(String prescribedMedicine) { this.prescribedMedicine = prescribedMedicine; }

    @Override
    public String getSummary() {
        return "[Adult] ID:" + getId() + " | " + getName() + " | Age:" + getAge() + " | BP:" + (bloodPressure==null?"N/A":bloodPressure) + " | Dx:" + (diagnosis==null?"N/A":diagnosis);
    }

    @Override
    public String toString() {
        return "--- ADULT PATIENT ---\n" + super.toString() +
               "\nHeight: " + heightCm + " cm" +
               "\nWeight: " + weightKg + " kg" +
               "\nBlood Pressure: " + (bloodPressure==null?"N/A":bloodPressure) +
               "\nTemperature: " + (temperature==null?"N/A":temperature) +
               "\nMaintenance: " + (maintenanceMedicine==null?"N/A":maintenanceMedicine) +
               "\nHealth Condition: " + (healthCondition==null?"N/A":healthCondition) +
               "\nDiagnosis: " + (diagnosis==null?"N/A":diagnosis) +
               "\nPrescribed Medicine: " + (prescribedMedicine==null?"N/A":prescribedMedicine) +
               "\n---------------------------";
    }
}
