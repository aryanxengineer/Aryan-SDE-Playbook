# OOP: Abstraction (Abstract Class vs Interface)

## 1. What Is Abstraction?

Abstraction is an OOP principle that hides unnecessary implementation details and exposes only the essential functionality to the user.

It focuses on **what an object does rather than how it does it.**

In Java, abstraction is commonly achieved using:
- Abstract classes
- Interfaces

**Real-World Example:**

When you use an ATM, you can withdraw money without knowing how the bank verifies your account, communicates with its database, or processes the transaction internally.

You interact with the available operations without needing to understand their implementation.

## 2. Abstract Class

An abstract class is a class declared using the `abstract` keyword that cannot be instantiated directly.

It can contain:
- Abstract methods (methods without a body).
- Concrete methods (methods with a body).
- Instance variables and static variables.
- Constructors.
- Static methods.

An abstract class can provide shared state and common implementation for its subclasses.

**Example:**

```java
abstract class Animal {
    String name;

    Animal(String name) {
        this.name = name;
    }

    abstract void makeSound();

    void sleep() {
        System.out.println(name + " is sleeping");
    }
}
```

```java
class Dog extends Animal {
    Dog(String name) {
        super(name);
    }

    @Override
    void makeSound() {
        System.out.println("Bark");
    }
}
```

```java
Dog dog = new Dog("Buddy");

dog.makeSound();
dog.sleep();
```

**Key Points:**
- An abstract class can have both abstract and concrete methods.
- It can have constructors and instance variables.
- A class can extend only one class, whether abstract or concrete.
- An abstract class can implement one or more interfaces.
- A subclass must implement inherited abstract methods unless the subclass is also abstract.

## 3. Interface

An interface defines a contract that specifies what functionality a class must provide.

A class implements an interface using the `implements` keyword.

An interface can contain:
- Abstract methods.
- Default methods with implementations.
- Static methods with implementations.
- Private methods with implementations.
- Constants, which are implicitly `public static final`.

An interface does not have constructors or instance variables.

**Example:**

```java
interface Flyable {
    void fly();
}
```

```java
class Bird implements Flyable {
    @Override
    public void fly() {
        System.out.println("Bird is flying");
    }
}
```

```java
Bird bird = new Bird();
bird.fly();
```

**Key Points:**
- A class can implement multiple interfaces.
- An interface can extend multiple interfaces.
- Interface abstract methods are implicitly `public abstract`.
- A class implementing an interface must provide implementations for its abstract methods unless the class is abstract.
- Interfaces can provide default and static methods with implementations.

## 4. Abstract Class vs Interface

| Feature | Abstract Class | Interface |
|---|---|---|
| Purpose | Shared state and implementation | Contract or capability |
| Declaration | `abstract class` | `interface` |
| Abstract methods | Allowed | Allowed |
| Concrete methods | Allowed | Allowed through default, static, and private methods |
| Instance variables | Allowed | Not allowed |
| Constructors | Allowed | Not allowed |
| Constants | Allowed | Implicitly `public static final` |
| Inheritance | A class can extend one class | A class can implement multiple interfaces |
| Keyword | `extends` | `implements` |

## 5. How to Decide Which One to Use

### Use an Abstract Class When:

- Related classes share common state.
- Related classes need shared implementation.
- You want to define a common base class.
- Subclasses represent specialized versions of the same general type.

**Example:** `Animal` → `Dog`, `Cat`

Both animals have common state and behavior, but each can implement its own `makeSound()` method.

### Use an Interface When:

- Different classes need to follow the same contract.
- You want to define a capability that multiple unrelated classes can implement.
- You need a class to support multiple types.
- You want to reduce dependency on a specific implementation.

**Example:** `Flyable` → `Bird`, `Airplane`

A bird and an airplane are different types of entities, but both can implement the ability to fly.

## 6. Important Interview Points

- An abstract class cannot be instantiated directly.
- An abstract class can have zero abstract methods.
- An interface can contain methods with implementations.
- A class can extend only one class but implement multiple interfaces.
- An abstract class can implement an interface.
- An interface can extend multiple interfaces.
- Both abstract classes and interfaces support abstraction.
- Abstraction focuses on exposing essential functionality; encapsulation controls access to internal state.

## 7. Key Takeaway

> Abstract classes are useful for sharing state and implementation among related classes. Interfaces are useful for defining contracts and capabilities that different classes can implement.

