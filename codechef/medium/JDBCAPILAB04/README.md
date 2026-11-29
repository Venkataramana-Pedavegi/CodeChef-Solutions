# JDBCAPILAB04

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

### Bank Transfer using JDBC

You are building a simple banking application using `Java JDBC` and an in-memory `SQLite database`.

Two bank accounts are initially stored in the database. Each account contains:

- id : account ID
- name : account holder name
- balance : current account balance

You are then given a request to transfer an amount from one account to another.

Complete the `transferFunds()` method to transfer an amount between two bank accounts using a JDBC transaction.

Assume the database already contains the following table:

```
CREATE TABLE accounts (
    id INTEGER PRIMARY KEY,
    name TEXT,
    balance REAL
);

```

The method receives:

- a valid JDBC Connection
- source account ID
- destination account ID
- transfer amount

The transfer must be performed as a  **single transaction**.

 **Task** 

Implement `transferFunds()` so that it:

- Disables auto-commit
- Uses PreparedStatement to deduct the amount from the source account.
- Deducts the amount only when the source account has sufficient balance.
- Uses another PreparedStatement to add the amount to the destination account.
- Calls:

```
con.commit();

```

only when both updates affect exactly one account.

- Calls:

```
con.rollback();

```

if either update fails.

- Handles SQLException by rolling back the transaction and rethrowing the exception.
- Restores auto-commit mode before the method finishes.
- Returns true when the transfer is committed and false when the transfer is rolled back.

## Solution

**Language:** C++  
**Runtime:** N/A  
**Memory:** N/A  
**Submitted:** 2026-11-29T13:58:20.272Z  

```cpp
setAutoCommit(false) prevents each SQL statement from being committed separately. It allows related operations to be completed as one transaction, where commit() saves all changes and rollback() cancels them if an error occurs.
```

---

[View on CodeChef](https://www.codechef.com/problems/JDBCAPILAB04)