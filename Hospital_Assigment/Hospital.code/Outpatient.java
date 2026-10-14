package Hospital;

public class Outpatient extends Patient {
    double LabCharge;

    public Outpatient(String Name, double ConsultFee, double LabCharge) {
        super(Name, ConsultFee);
        this.LabCharge = LabCharge;
    }

    public double CalculateBill() {
        return LabCharge + ConsultFee;
    }

    @Override
    public void DisplayInfo() {
        super.DisplayInfo();
        System.out.println("Lab Charge: $" + LabCharge);
        System.out.println("Total Bill: $" + CalculateBill());
        System.out.println("----------------------");
    }
}