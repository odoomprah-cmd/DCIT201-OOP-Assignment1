# Question 2 – Inheritance (Transport Fare System)

## Overview

This project implements a transport fare system using inheritance in Java. It demonstrates how different vehicle types can share common properties and methods while maintaining their own specific behaviours.

## Class Hierarchy

```text
Vehicle
├── Trotro
├── Taxi
└── IntercityBus
    └── VipBus
```

## Classes

- **Vehicle:** The parent class containing common vehicle information, including registration number, capacity, and base fare.
- **Trotro:** Extends Vehicle and calculates fares using a rate of GHS 0.80 per kilometre.
- **Taxi:** Extends Vehicle, has a fixed capacity of four passengers, and adds a 20% surcharge when air conditioning is available.
- **IntercityBus:** Extends Vehicle and introduces a transport company attribute.
- **VipBus:** Extends IntercityBus and charges 1.5 times the normal intercity fare.

## Runtime Polymorphism

The `VehicleTest` class uses a `Vehicle[]` array to store different vehicle objects. A loop calls `getDetails()` and `calculateFare()` on each object.

Java determines the appropriate overridden method at runtime based on the actual object type.

## Final Method Experiment

The `getRegistrationNumber()` method in Vehicle is declared `final`. Attempting to override it in Taxi causes a compilation error because final methods cannot be overridden by subclasses.

## Testing

The program tests four vehicle types and calculates their fares for a 20-kilometre journey.

## AI Use Disclosure

AI assistance was used to explain programming concepts, identify errors, and guide debugging. The implementation and understanding of the solution are my responsibility.
