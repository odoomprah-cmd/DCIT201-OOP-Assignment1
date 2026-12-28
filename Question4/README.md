# Question 4: Student Notification Service

## 1. Introduction

This project implements a Student Notification Service using Java Object-Oriented Programming concepts. It demonstrates abstraction, inheritance, interfaces, encapsulation, and polymorphism.

The system supports SMS, email, and push notifications.

## 2. Class Structure

- **Notification.java:** An abstract parent class containing common notification information and the final `send()` method.
- **Schedulable.java:** An interface that defines the scheduling behaviour.
- **SmsNotification.java:** Handles SMS notifications, validates phone numbers, and calculates SMS charges.
- **EmailNotification.java:** Handles email notifications and validates email addresses.
- **PushNotification.java:** Handles push notifications and validates device tokens.
- **NotificationService.java:** Stores notifications, sends them, calculates total costs, and schedules eligible notifications.
- **NotificationTest.java:** Tests the notification service.

## 3. Abstraction

The `Notification` class is abstract because it represents a general notification rather than a specific communication channel.

It declares abstract methods that subclasses must implement:
- `getChannel()`
- `isValidRecipient()`
- `getCost()`

The subclasses provide their own implementations.

## 4. Why Notification Is an Abstract Class

An abstract class is appropriate because SMS, email, and push notifications share common properties such as recipient and message.

It also provides shared functionality through the constructor, getters, and final `send()` method.

Attempting to instantiate the abstract class directly using `new Notification(...)` produces a compiler error because abstract classes cannot be instantiated.

## 5. Why Schedulable Is an Interface

`Schedulable` is an interface because it defines a behaviour that different notification classes can implement.

SMS and email notifications implement the interface, while push notifications do not.

This allows the system to schedule only notifications that support scheduling.

## 6. Notification Validation and Costs

- SMS recipients must contain 10 digits and begin with zero.
- SMS costs GHS 0.05 for every 160 characters or part thereof.
- Email addresses must contain an @ symbol and a dot after it.
- Email notifications are free.
- Push notification tokens must begin with `tok_` and contain at least 12 characters.
- Push notifications are free.

## 7. Polymorphism

The `NotificationService` stores different notification objects in a `List<Notification>`.

When `sendAll()` is called, Java executes the appropriate overridden methods for each notification type.

The `scheduleAll()` method uses pattern matching with `instanceof` to identify notifications that implement `Schedulable`.

## 8. Testing

The test class creates:
- A valid SMS notification.
- A valid email notification.
- A valid push notification.
- An invalid SMS notification.
- An SMS notification longer than 160 characters.

It tests sending, validation, cost calculation, and scheduling.

## 9. Conclusion

This project demonstrates how abstraction and interfaces help create a flexible notification system. New notification channels can be added without changing the general notification service.
