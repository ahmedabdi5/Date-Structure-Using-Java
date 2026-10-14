# Outpatient Class – Java

This class demonstrates important Object-Oriented Programming (OOP) concepts:

- **Inheritance:** `Outpatient extends Patient` inherits attributes and methods from the `Patient` class.
- **Attribute:** `LabCharge` stores the laboratory test fee.
- **Constructor:** Initializes patient details and uses `super(Name, ConsultFee)` to call the parent class constructor.
- **CalculateBill():** Calculates the total bill using `LabCharge + ConsultFee`.
- **Method Overriding:** `@Override` modifies `DisplayInfo()` to display outpatient details and the total bill.
- **Code Reuse:** `super.DisplayInfo()` displays the patient's name and consultation fee from the parent class.