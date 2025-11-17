public class ChildPatient extends Patient{
    private String guardianName;
    private int heightCm;
    private int weightKg;
    private String immunizationStatus;
    private String healthCondition;
    private String diagnosis;
    private String prescribedMedicine;

    public ChildPatient() { super(); }

    public String getGuardianName() { return guardianName; }
    public void setGuardianName(String guardianName) { this.guardianName = guardianName; }
    public int getHeightCm() { return heightCm; }
    public void setHeightCm(int heightCm) { this.heightCm = heightCm; }
    public int getWeightKg() { return weightKg; }
    public void setWeightKg(int weightKg) { this.weightKg = weightKg; }
    public String getImmunizationStatus() { return immunizationStatus; }
    public void setImmunizationStatus(String immunizationStatus) { this.immunizationStatus = immunizationStatus; }
    public String getHealthCondition() { return healthCondition; }
    public void setHealthCondition(String healthCondition) { this.healthCondition = healthCondition; }
    public String getDiagnosis() { return diagnosis; }
    public void setDiagnosis(String diagnosis) { this.diagnosis = diagnosis; }
    public String getPrescribedMedicine() { return prescribedMedicine; }
    public void setPrescribedMedicine(String prescribedMedicine) { this.prescribedMedicine = prescribedMedicine; }

    @Override
    public String getSummary() {
        return "[Child] ID:" + getId() + " | " + getName() + " | Age:" + getAge() + " | Guardian:" + (guardianName==null?"N/A":guardianName) + " | Immunization:" + (immunizationStatus==null?"N/A":immunizationStatus);
    }

    @Override
    public String toString() {
        return "--- CHILD PATIENT ---\n" + super.toString() +
               "\nGuardian: " + (guardianName==null?"N/A":guardianName) +
               "\nHeight: " + heightCm + " cm" +
               "\nWeight: " + weightKg + " kg" +
               "\nImmunization: " + (immunizationStatus==null?"N/A":immunizationStatus) +
               "\nHealth Condition: " + (healthCondition==null?"N/A":healthCondition) +
               "\nDiagnosis: " + (diagnosis==null?"N/A":diagnosis) +
               "\nPrescribed Medicine: " + (prescribedMedicine==null?"N/A":prescribedMedicine) +
               "\n---------------------------";
    }
}
