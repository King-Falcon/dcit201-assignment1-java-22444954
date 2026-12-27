# DCIT 201 Assignment 1

**Name:** Boansi Prince Agyei
**Student ID:** 22444954
**Repository:** https://github.com/King-Falcon/dcit201-assignment1-java-22444954

## Question 1: Encapsulation

### How to run
```
cd q1-encapsulation
javac *.java
java WalletTest
```

### Output
```
Ama Mensah (024****567): GHS 1650.00
John Mensah (055****543): GHS 300.00
Transactions: 3
Balance: GHS 1650.0
```

### README Question Answer
The class has no setBalance().If we included this method, someone could change the wallet balance to any amount without depositing money. There is no getPin() because this would expose confidential information and make it easier for unauthorized people to access the wallet. This is possible because of encapsulation, which protects sensitive data from unauthorized access or modification. If it was public, any class could directly change it without following the wallet's rules

## AI use
At each point of writing a code, I used AI to cross check whether what is written is either on point or needs some correction before i look through to push it to my repository

### Question 2: Inheritance

### How to run
```
cd q2-encapsulation
javac *.java
java VehicleTest
```

## Output
```
Taxi.java:38: error: getRegistrationNumber() in Taxi cannot override getRegistrationNumber() in Vehicle
    public String getRegistrationNumber() {
                  ^
  overridden method is final
1 error
```

## README Question 2 Answer
                 Vehicle
                    |
          +---------+----------+
          |         |          |
        Trotro     Taxi    IntercityBus
                               |
                             VipBus

The final keyword prevents subclasses from changing the implementation of a method. In this question, it ensures that all vehicle types use the same registration-number getter inherited from the Vehicle class. This helps maintain consistency and protects the intended behaviour of the parent class hence the meaning for the error

## AI Use
I used AI to generate the diagram for inheritance, crosschecked it with my initital diagram and made the editing where neccessary. I also cross checked my code is either on point or needs some correction before i look through to push it to my repository

## Question 3: Polymorphism


### Output
```
EMPLOYEE PAYROLL   
==============================
Staff ID: EMP001 | Name: Nkansah Lilwin | Role: Salaried | Pay: GHS 5000.00
Staff ID: EMP002 | Name: Kwaku Manu | Role: Hourly | Pay: GHS 3500.00
Staff ID: EMP003 | Name: Akosua Boateng | Role: Commission | Pay: GHS 2500.00
Staff ID: EMP004 | Name: Kofi Asare | Role: Intern | Pay: GHS 1200.00

Total Payroll: GHS 12200.00

BONUS CALCULATIONS
10% Bonus: GHS 350.00
15% Bonus: GHS 525.00

EMPLOYEE DESCRIPTIONS
Nkansah Lilwin is on a fixed amount.
Kwaku Manu worked 170.0 hours.
Akosua Boateng made sales worth GHS 10000.0.
Kofi Asare is on a fixed amount.
```

### README Question 3 Answer

### 1. Compile-time Polymorphism

Compile-time polymorphism is demonstrated through method overloading in the `Payroll` class.

The `calculateBonus()` method has two versions:

- `calculateBonus(Employee e)` calculates a bonus of 10% of the employee's pay.
- `calculateBonus(Employee e, double percent)` calculates a bonus using a percentage provided by the user.

Java determines which method to execute based on the number and types of arguments supplied. This is known as compile-time polymorphism.

### 2. Run-time Polymorphism

Run-time polymorphism is demonstrated through method overriding in the employee subclasses.

The `HourlyEmployee` and `CommissionEmployee` classes override `calculatePay()` and `getRole()`, while the `Intern` class overrides `getRole()`.

When the program calls these methods, Java executes the appropriate implementation based on the actual object being referenced.

### 3. Why Each Employee Prints the Correct Role

Although all employees are stored in an `Employee[]` array, each object retains its actual class type.

The `toString()` method in the parent class calls `getRole()` and `calculatePay()` instead of directly accessing the fields.

Java uses dynamic method dispatch to execute the overridden methods belonging to each employee's actual class. Therefore, each employee displays the correct role and pay.

This demonstrates inheritance, method overriding and run-time polymorphism.

## AI use
I used AI to understand the basic fundamaentals of polymorphsim better. I used it to also fix any error I got when compiling and added some improvement where neccessary. I also tested out different ways of writing simillar methods at some points


### Question 4 - Abstraction



## README Question 4 Answer

# Abstraction in the Student Notification Service

## 1. Why Notification is an Abstract Class

The `Notification` class is abstract because it provides common properties and methods shared by all notification types, such as recipient, message, getters and the send method.

It also contains abstract methods that must be implemented by its subclasses. An abstract class cannot be instantiated directly. This ensures that notifications are created through specific channels such as SMS, Email or Push.

## 2. Why Schedulable is an Interface

`Schedulable` is an interface because it defines a capability that certain notification types can perform.

SMS and Email notifications implement this interface because they can be scheduled, while Push notifications do not implement it. This allows the system to schedule only notifications that support scheduling.

## 3. Attempting to Instantiate Notification

When I tried to create an object directly using `new Notification()`, the compiler produced an error:

## Output
```
NotificationTest.java:10: error: Notification is abstract; cannot be instantiated
        Notification n = new Notification("0241234567", "Hello");
                         ^
1 error
```

This happens because abstract classes cannot be instantiated directly. They must be extended by another class that provides implementations for their abstract methods.

Overall, abstraction helps hide implementation details and exposes only the necessary methods. It makes the notification system easier to maintain, extend and manage because different notification channels follow a common structure while implementing their own specific behaviours.
 
## AI use
I used AI (Claude) to determine the structure of how the code will be in some parts. No code wriiten was used, it gave me different variable to figure out and insert and chnage what is necessary to be appropraite to the question's demanded answer