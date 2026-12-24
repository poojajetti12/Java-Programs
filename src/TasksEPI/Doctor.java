package TasksEPI;

// Parent class
public class Doctor {

    int did;
    String dname;
    String specialization;

    public Doctor(int did, String dname, String specialization) {
        this.did = did;
        this.dname = dname;
        this.specialization = specialization;
    }

    // Getter methods
    public int getdid() {
        return did;
    }

    public String getdname() {
        return dname;
    }

    public String getspecialization() {
        return specialization;
    }

    // Setter methods
    public void setdid(int did) {
        this.did = did;
    }

    public void setdname(String dname) {
        this.dname = dname;
    }

    public void setspecialization(String specialization) {
        this.specialization = specialization;
    }

    // Display method
    public void displayDetails() {
        System.out.println("Doctor ID: " + did);
        System.out.println("Doctor Name: " + dname);
        System.out.println("Specialization: " + specialization);
    }
}

// Child class
class Surgeon extends Doctor {

    private String surgerytype;
    private int yearsofexp;

    public Surgeon(int did, String dname, String specialization,
                   String surgerytype, int yearsofexp) {

        super(did, dname, specialization);

        this.surgerytype = surgerytype;
        this.yearsofexp = yearsofexp;
    }

    // Method overriding
    @Override
    public void displayDetails() {

        super.displayDetails();

        System.out.println("Surgery Type: " + surgerytype);
        System.out.println("Years of Experience: " + yearsofexp);
    }
}
// Main class
class DoctorTest {

    public static void main(String[] args) {

        Surgeon s = new Surgeon(
            101, "Ravi", "General Surgery",
            "Heart Surgery", 12
        );

        s.displayDetails();
    }
}