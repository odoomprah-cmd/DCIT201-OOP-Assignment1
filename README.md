# Question 1: MoMoWallet System

## 1. Introduction

The MoMoWallet system is a Java program that simulates basic mobile money operations. It allows users to deposit money, withdraw money, transfer funds between wallets, and change their PIN.

The system was developed using Object-Oriented Programming (OOP) principles, particularly encapsulation.

## 2. Object-Oriented Programming Concept: Encapsulation

Encapsulation is the process of combining data and methods into a single class while restricting direct access to the internal data.

In this project, the important wallet fields are declared `private`. This prevents other classes from accessing or modifying them directly.

Public methods are provided to allow controlled access to the wallet's information and operations.

## 3. Why There Is No setBalance() Method

A `setBalance()` method would allow external classes to change the wallet balance directly without following the required transaction rules.

This could result in incorrect balances, unauthorized changes, and bypassing the daily withdrawal limit.

Instead, balance changes are controlled through methods such as:

- `deposit()`
- `withdraw()`
- `transfer()`

These methods ensure that transactions follow the system's validation rules.

## 4. Why There Is No getPin() Method

The PIN is confidential authentication information.

Providing a `getPin()` method would expose the stored PIN to other classes, creating a security risk.

The system checks the PIN internally during withdrawals and PIN changes without revealing the stored PIN.

## 5. Risks of Making Balance Public

If the balance field were declared public, other classes could modify it directly.

This could lead to:

- Unauthorized changes to wallet balances.
- Negative or invalid balances.
- Bypassing transaction validation.
- Ignoring the daily withdrawal limit.
- Reduced security and reliability.

Keeping the balance private protects the integrity of the wallet.

## 6. Testing

The `WalletTest` class was used to test the functionality of the MoMoWallet system.

The following operations were tested:

1. Successful deposit.
2. Unsuccessful deposit using a negative amount.
3. Successful withdrawal.
4. Successful money transfer.
5. Successful PIN change.
6. Withdrawal using an incorrect PIN.
7. Withdrawal exceeding the available balance.
8. Withdrawal exceeding the daily limit.
9. Invalid phone-number validation using exception handling.
10. Displaying wallet information using `toString()`.

## 7. How to Compile and Run the Program

The program requires the Java Development Kit (JDK).

### Step 1: Open the terminal

Open the Question1 project folder in Visual Studio Code and open the integrated terminal.

### Step 2: Compile the Java files

Run the following command:

```bash
javac MoMoWallet.java WalletTest.java
```

### Step 3: Execute the test program

Run:

```bash
java WalletTest
```

The program displays the results of the wallet operations in the terminal.

## 8. Sample Output

```text
true
2000.0
false
true
1950.0
true
1920.0
30.0
true
true
false
false
true
false
Invalid phone number format
Daniel (054****789): GHS 5910.00
Prah (050****321): GHS 30.00
```

## 9. AI Use Disclosure

AI assistance was used to explain Object-Oriented Programming concepts, identify programming errors, review code, and guide debugging.
