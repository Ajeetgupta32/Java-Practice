package Assignment;

import java.util.Scanner;

class Patient{
    private int PatientID;
    private String PatientName;
    private int PatientAge;

    public Patient(int patientID, String patientName, int patientAge){
        this.PatientID = patientID;
        this.PatientName = patientName;
        this.PatientAge = patientAge;
    }
    public int getPatientID() {
        return PatientID;
    }
    public void setPatientID(int patientID) {
        PatientID = patientID;
    }
    public String getPatientName() {
        return PatientName;
    }
    public void setPatientName(String patientName) {
        PatientName = patientName;
    }
    public int getPatientAge() {
        return PatientAge;
    }
    public void setPatientAge(int patientAge) {
        if (PatientAge > 0) {
            this.PatientAge = PatientAge;
        } else {
            throw new IllegalArgumentException("Age must be greater than 0.");
        }
    }
    public void displayPatient(){
        System.out.println("Patient ID: " + PatientID);
        System.out.println("Patient Name: " + PatientName);
        System.out.println("Patient Age: " + PatientAge);
    }

}

public class Question_1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        String choice = "y";

        while (choice.equalsIgnoreCase("y")) {
            System.out.print("Enter Patient ID: ");
            int patientID = input.nextInt();

            System.out.print("Enter Patient Name: ");
            String patientName = input.next();

            System.out.print("Enter Patient Age: ");
            int patientAge = input.nextInt();

            try {
                Patient patient = new Patient(patientID, patientName, patientAge);
                patient.displayPatient();
            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            }

            System.out.print("\nDo you want to enter another patient? (y/n): ");
            choice = input.next();
            System.out.println();
        }

        System.out.println("Program ended.");
        input.close();
    }
}

