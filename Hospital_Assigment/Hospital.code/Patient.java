package Hospital;

public class Patient {
    String Name;
    double ConsultFee;

    public Patient(String Name, double ConsultFee) {
        this.Name = Name;
        this.ConsultFee = ConsultFee;
    }

    public void DisplayInfo() {
        System.out.println("Patient Name: " + Name);
        System.out.println("Consult Fee: $" + ConsultFee);
    }
}


