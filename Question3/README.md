# Question 3: Staff Payroll Management System

## 1. Introduction

This project implements a Staff Payroll Management System using Java Object-Oriented Programming concepts. It demonstrates inheritance, encapsulation, method overriding, method overloading, and polymorphism.

The system calculates employee salaries, hourly wages, overtime pay, commission, bonuses, and total payroll.

## 2. Class Structure

The project consists of six Java classes:

### Employee.java
This is the parent class containing the common employee attributes:
- Name
- Staff ID
- Monthly salary

It provides methods to retrieve employee information, calculate pay, identify employee roles, and display employee details using `toString()`.

### HourlyEmployee.java
This class inherits from `Employee`. It calculates employee wages based on hours worked.

- The first 160 hours are paid at the normal hourly rate.
- Additional hours are paid at 1.5 times the normal hourly rate.

### CommissionEmployee.java
This class inherits from `Employee`. It calculates total pay by adding the employee's base salary to the commission earned from sales.

### Intern.java
This class inherits from `Employee` and receives a fixed stipend of GHS 1,200.

### Payroll.java
This class contains methods for:
- Calculating total payroll.
- Calculating a standard 10% bonus.
- Calculating bonuses using a specified percentage.
- Describing employees based on their actual employee types.

### PayrollTest.java
This class tests the payroll system by creating different employee objects, storing them in an `Employee` array, and demonstrating the payroll calculations.

## 3. Polymorphism

### Compile-Time Polymorphism

Compile-time polymorphism is demonstrated through method overloading in the `Payroll` class.

The `calculateBonus()` method has two versions:
- One accepts an employee and calculates a 10% bonus.
- The other accepts an employee and a percentage to calculate a custom bonus.

Java determines which method to execute based on the arguments supplied.

### Runtime Polymorphism

Runtime polymorphism is demonstrated through method overriding.

The `HourlyEmployee` and `CommissionEmployee` classes override the `calculatePay()` method to provide their own salary calculations.

The subclasses also override `getRole()` to return their respective employee roles.

The `Intern` class overrides `getRole()` to identify an employee as an intern.

## 4. Use of Employee Array

An `Employee` array stores different types of employee objects, including ordinary employees, hourly employees, commission employees, and interns.

Although the array is declared using the parent class `Employee`, Java executes the overridden methods belonging to each object's actual class.

This demonstrates runtime polymorphism.

The `describe()` method also uses pattern matching with `instanceof` to identify hourly and commission employees and retrieve their specific information.

## 5. Testing

The `PayrollTest.java` class demonstrates the functionality of the payroll system by:

- Creating one object of each employee type.
- Storing the objects in an `Employee` array.
- Displaying employee details.
- Calculating the total payroll.
- Testing both overloaded bonus methods.
- Describing each employee according to their type.

## 6. Conclusion

This project demonstrates how inheritance and polymorphism can be used to build a flexible payroll management system in Java. It also shows how method overloading and method overriding allow different objects to perform related operations in different ways.
