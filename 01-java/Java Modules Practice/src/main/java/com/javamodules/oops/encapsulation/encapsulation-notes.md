# Encapsulation

## 1. What Is Encapsulation?

Encapsulation is an OOP principle that combines data (fields) and the methods that operate on that data into a single unit (class).

It also allows us to control how the internal state of an object can be accessed or modified.

**Key Idea:** Protect an object's internal state and provide controlled access to it.

**Real-World Example:**

An ATM allows users to perform operations such as withdrawing money, depositing money, and checking their balance.

Users cannot directly access or modify the bank's internal account balance. They must interact through the operations provided by the ATM.

Similarly, in Java, we can restrict direct access to an object's fields and expose controlled methods instead.

## 2. Problem Without Encapsulation

If a class exposes its data publicly, other parts of the program can modify it without any validation.

For example:

```java
class BankAccount {
    public double balance;
}
```

```java
BankAccount account = new BankAccount();

account.balance = 1000;
account.balance = -5000;
```

**Problem:** The balance can be changed to an invalid value without any control.

This can lead to inconsistent or invalid object states.

## 3. How Encapsulation Solves This Problem

Encapsulation allows us to:

- Restrict direct access to internal data using access modifiers such as `private`.
- Provide controlled methods to read or modify the data.
- Validate input before changing the object's state.
- Protect the object from entering an invalid state.

## 4. Getters and Setters

A getter is a method used to retrieve the value of a private field.

A setter is a method used to modify the value of a private field, usually with validation.

**Example:**

```java
class BankAccount {
    private double balance;

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        }
    }
}
```

```java
BankAccount account = new BankAccount();

account.setBalance(1000);
System.out.println(account.getBalance());

account.setBalance(-5000); // Rejected
```

**Output:**

```text
1000.0
```

The invalid balance is rejected because the setter controls how the field is modified.

## 5. Important Interview Points

- Encapsulation combines data and behavior into a class.
- Data hiding restricts direct access to an object's internal state.
- `private` prevents direct access to a field from outside its declaring class.
- Getters and setters provide controlled access to private fields.
- Setters can validate data before modifying the object's state.
- Encapsulation does not mean every field must have a getter and setter.

## 6. Important Observation

**Getters and setters alone do not guarantee proper encapsulation.**

For example, if a setter accepts every possible value without validation, the object can still enter an invalid state.

A well-encapsulated class should expose only the operations that are necessary and should protect its internal rules.

In some cases, a class may have a getter but no setter. In other cases, it may expose methods such as `deposit()` and `withdraw()` instead of providing a general-purpose setter.

**Key Takeaway:**

> Encapsulation is about controlling access to an object's internal state, not simply making fields private and generating getters and setters.

