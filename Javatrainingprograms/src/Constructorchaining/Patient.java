package Constructorchaining;

public class Patient  {
    int patientId;
    String patientName;
    String disease;
    double billAmount;
   
    
    // Constructor 1
    Patient(int id) {
        this(id, "Not Assigned");
    }

    // Constructor 2
    Patient(int id, String name) {
        this(id, name, "Not Diagnosed");
    }

    // Constructor 3
    Patient(int id, String name, String disease) {
        this(id, name, disease, 0.0);
    }

    // Constructor 4
    Patient(int id, String name, String disease, double amount) {
        this.patientId = id;
        this.patientName = name;
        this.disease = disease;
        this.billAmount = amount;
    }

    // Display patient information
    void display() {
    	System.out.println("Patient registration stared:");
        System.out.println("Patient ID: " + patientId);
        System.out.println("Patient Name: " + patientName);
        System.out.println("Disease: " + disease);
        System.out.println("Bill Amount: " + billAmount);
    }

    public static void main(String[] args) {
        Patient p = new Patient(101, "Rahul", "Fever", 2500.0);
        p.display();
    }
}

