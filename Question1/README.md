# Question 1 – Encapsulation (MoMoWallet)

## Overview

This project implements a Mobile Money Wallet system using the object-oriented programming concept of encapsulation.

## Class: MoMoWallet

The `MoMoWallet` class stores wallet information and controls access to sensitive data through private fields and public methods.

### Private Attributes

- `ownerName`
- `phoneNumber`
- `pin`
- `balance`
- `withdrawnToday`
- `transactionCount`

### Public Methods

- `deposit()` – Adds money to the wallet.
- `withdraw()` – Withdraws money after validating the PIN and daily withdrawal limit.
- `transfer()` – Transfers money between wallets.
- `changePin()` – Changes the wallet PIN after validation.
- `getMaskedPhone()` – Returns a masked phone number.
- `getBalance()` – Returns the current balance.
- `toString()` – Displays the wallet information.

## Encapsulation

Encapsulation protects the wallet's internal data by declaring attributes private. Access and modification are controlled through public methods.

For example, the balance cannot be changed directly from outside the class. Deposits and withdrawals must go through their respective methods.

## Testing

The `WalletTest` class tests deposits, withdrawals, transfers, PIN changes, invalid transactions, and wallet information.

## AI Use Disclosure

AI assistance was used to explain concepts and identify programming errors. The implementation and understanding of the solution are my responsibility.
