package Hospital;

public class HospitalMain {
    public static void main(String[] args) {

        Outpatient p1 = new Outpatient("Ahmed", 50, 30);
        Outpatient p2 = new Outpatient("Ali", 40, 20);

        Inpatient p3 = new Inpatient("Hassan", 100, 60, 3);
        Inpatient p4 = new Inpatient("Mohamed", 80, 50, 2);
        Inpatient p5 = new Inpatient("Omar", 70, 40, 4);

        p1.DisplayInfo();
        p2.DisplayInfo();
        p3.DisplayInfo();
        p4.DisplayInfo();
        p5.DisplayInfo();
    }
}