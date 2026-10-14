package Hospital;

public class Inpatient extends Patient {
    double RoomCharge;
    int NumberOfDays;

    public Inpatient(String Name, double ConsultFee,
                     double RoomCharge, int NumberOfDays) {
        super(Name, ConsultFee);
        this.RoomCharge = RoomCharge;
        this.NumberOfDays = NumberOfDays;
    }

    public double CalculateBill() {
        return (NumberOfDays * RoomCharge) + ConsultFee;
    }

    @Override
    public void DisplayInfo() {
        super.DisplayInfo();
        System.out.println("Room Charge: $" + RoomCharge);
        System.out.println("Number Of Days: " + NumberOfDays);
        System.out.println("Total Bill: $" + CalculateBill());
        System.out.println("----------------------");
    }
}