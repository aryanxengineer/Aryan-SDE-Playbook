# Polymorphism: overloading vs overriding; practice program

### What is polymorphism ?
> Polymorphism means one method can behave in different ways.

- Compile Time polymorphism ( Method Overloading ).
- Runtime Polymorphism ( Method Overriding ).

### Method Overloading
> Method Overloading means multiple methods with the same name but different parameters lists in the same class.


### Method Overriding
> Method Overriding occurs when a child class provides its own implementation of a method already defined in the parent class with the same signature.

### Overloading vs Overriding
| Feature              | Overloading  | Overriding   |
|----------------------|--------------|--------------|
| Class                | Same class   | Parent-Child |
| Method name          | Same         | Same         |
| Parameters           | Different    | Same         |
| Inheritance required | No           | Yes          |
| Binding              | Compile Time | Runtime      |
| Polymorphism type    | Compile Time | Runtime      |