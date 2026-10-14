# Inpatient Class – Java

This class demonstrates important Object-Oriented Programming (OOP) concepts:

- **Inheritance:** `Inpatient extends Patient` inherits attributes and methods from the `Patient` class.
- **Attributes:** `RoomCharge` stores the room charge, and `NumberOfDays` stores the number of days the patient stays.
- **Constructor:** Initializes the patient's details and uses `super(Name, ConsultFee)` to call the parent class constructor.
- **CalculateBill():** Calculates the total bill using `(NumberOfDays × RoomCharge) + ConsultFee`.
- **Method Overriding:** `@Override` modifies `DisplayInfo()` to display inpatient details and the total bill.
- **Code Reuse:** `super.DisplayInfo()` calls the parent class method to display the patient's name and consultation fee.