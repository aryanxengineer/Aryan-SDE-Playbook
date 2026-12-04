# OOP: Classes and Objects

## 1. Object-Oriented Programming (OOP)

OOP stands for Object-Oriented Programming.

It is a programming paradigm in which we organize software around objects that contain data (state) and methods (behavior).

Instead of writing a program only as a collection of functions, we model entities and their behavior using classes and objects.

**Why do we use OOP?**

- To organize code into logical units.
- To represent real-world or application-specific entities.
- To make code easier to maintain, reuse, and extend.

## 2. Class

A class is a blueprint or template used to create objects.

It defines the properties (data) and behaviors (methods) that its objects will have.

**Example:**

Imagine we have a `Student` class.

It can define:

- Properties: name, age, rollNumber
- Behaviors: study(), attendClass()

The class defines what a student object can contain and do, but it does not represent one particular student.

## 3. Object

An object is an instance of a class.

It has its own state (the values of its properties) and can perform the behaviors defined by its class.

**Example:**

If `Student` is a class, then Rahul, Aryan, and Chandan can be individual student objects.

Each object can have different property values.

| Object | Name | Age |
|---|---|---|
| Student 1 | Rahul | 20 |
| Student 2 | Aryan | 22 |
| Student 3 | Chandan | 21 |

All three objects are created from the same class, but each has its own state.

## 4. Java Example

```java
class Student {
    String name;
    int age;

    void study() {
        System.out.println(name + " is studying");
    }
}

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.name = "Rahul";
        s1.age = 20;

        Student s2 = new Student();
        s2.name = "Aryan";
        s2.age = 22;

        s1.study();
        s2.study();
    }
}
```

**Output:**

```text
Rahul is studying
Aryan is studying
```

### Understanding the Example

- `Student` is the class.
- `name` and `age` are instance variables.
- `study()` is an instance method.
- `s1` and `s2` are reference variables.
- `new Student()` creates a new Student object.
- `s1` and `s2` refer to two different objects.

## 5. Important Interview Points

- A class is a blueprint; an object is an instance of that class.
- A class can be used to create multiple objects.
- Each object has its own instance variables.
- Objects can share the same method definitions while maintaining different states.
- In Java, objects are generally created using the `new` keyword, although objects can also be created through other mechanisms.

**Remember:** The class defines the structure and behavior. The object is the actual instance that holds its own state.

