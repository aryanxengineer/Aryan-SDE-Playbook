# JDK vs JRE vs JVM, compile and run flow; install JDK and IntelliJ

### 1. JDK vs JRE vs JVM

> Java Development Kit is a software development kit used to develop Java applications. It provides compiler **javac**, JRE and debugging tools. Used by developer to write, compile and debug the Java applications.

> Java Runtime Environment is a software package that provides JVM **Java Virtual Machine**, class libraries and other components to run Java applications. Used by end users to run Java applications without needing development tools.

> Java Virtual Machine is a virtual abstract machine that provides an environment to execute Java bytecode.

#### Why Java is platform independent ?
> Java code compiles into bytecode not in machine code. Java bytecode can run on any machine that has JVM. JVM implementations exist for Linux, Windows, and macOS, the same java program can run on different platforms without modification. This is why java is called "Write Once Run Anywhere". 

### 2. Compilation and Execution Flow

- Java source code is compiled into bytecode by the Java compiler (javac).
- When we run the Java program, the OS starts a JVM process.
- Inside that process, the JVM loads bytecode using the ClassLoader and executes it using the Interpreter and JIT compiler.
- The JVM creates and manages Java runtime threads as needed.
- The OS schedules the native threads for CPU execution and manages system resources.
- The CPU executes the native machine instructions.


# Variables, data types, operators, type casting

### 3. Variables
> Variable is name of memory location used like a container to store value during Java program execution.

- **Local Variable:** Local variable is declared inside the method including parameters that receive values when the method is called.

- **Instance Variable:** An Instance variable is declared inside the class but outside methods, and it stores data specific to each object.

- **Static Variable:** A static variable is declared inside a class using the static keyword and is shared among all objects of that class.


### 4. Data Types
> Datatype specify different sizes and values that can be stored in the variable and constant.

- **Primitive:** Non-numeric type (boolean and char) and Numeric type [ Integer (byte, short, int, long) and Floating point (float and double) ]
- **Non-primitive:** Classes, String, Arrays, Objects, Enums, Record and Interfaces.



### 5. Operators
> An operator in Java is a symbol that perform operations on variables and values.

```
Unary Operator → ( ++,  - - )
Arithmetic Operators → ( +,  -,  *,  /,  % )
Shift Operators → ( <<,  >>,  >>>)
    `<<` → All of the bits shift to left by a given number using this operator.
    `>>` → All of the bits shift to right by a given number using this operator.
    `>>>` → It is similar to the right shift operator (signed). However, the vacant leftmost position is occupied with 0 in place of the signed bit
Relational Operators → ( <,  >,  ≤,  ≥,  ==, ≠ )
Bitwise Operators → ( |,  &,  ^,  ~ )
Logical Operators → ( &&,  ||,  ! )
Ternary Operator → (  ? :  )
Assignment Operators → ( =,  +=,  *=,  /=,  %= )                                                                                                         
```

### 6. Type Casting
> Typecasting is a fundamental concept that allows developers to convert data from one type to another type.

- **Widening:** Also known as implicit, done by automatically by the compiler. 
- **Narrowing:** Also known as explicit, done by programmers manually.



# Arrays and methods

### 7. Arrays
> An array is a collection of elements of same data type stored in contiguos memory locations and accessed using an index.

**Why array is needed ?**<br>
Managing thousands of values becomes difficult but with array it is easy to store and process multiple values.

**Characteristics**<br>
- Same datatype
- Fixed size
- Indexed
- Insertion
- Traversing using for and enhaced for loop
- Length property in an arrya.

**Advantages**<br>
- Fast access
- Easy traversal
- Less memory overhead

**Disadvantages**<br>
- Fixed size
- Insertion in middle is costly
- Deletion is costly

**Methods of creating Arrays**<br>
- int[] arr = {1, 2, 3, 4};
- int[] arr = new int[4];

**Why index starts from 0 ?**<br>
Internally array uses a forumula to calculate the address = base address + (index x size) Now accessing first value we need only base address so if we start from 1 we'll never get the first value but with 0 we can easily access all values without loosing first value.

### 8. Methods
> A method is a block of code that performs a specific task and can be used whenever needed. Methods can be static or non-static. 


**Why methods ?**<br>
- Code reusability
- Better readability
- Easy maintainance

**Types of methods**
- No returntype no parameters
- returntype no parameters
- No returntype but parameters
- returntype with parameters

**Method Overloading**
- Same method name but different parameters and can be different numbers of parameters

**Pass by value in Java**
- In java we only pass copy of variable not the actual value for example - copy of primitive variable, copy of non-primitive reference variable

- C++ supports both pass by value and reference where we pass actual reference to the method not the copy of reference variable.

**Method stack memory**
- In java, every method call creates a new stack in the memory named call stack memory.


# Constructors, this, static, final; write 3 small programs



### 9. Constructor
> A constructor is used to initialize objects and is automatically invoked when an object is created.

**Properties**
- same name as class
- no return type
- initializes objects

**Types of constructors**
- Default constructors
- Parameterized constructors
- Copy constructor


### 10. this keyword
>  The this keyword refers to the current object of a class and is commonly used to differentiate instance variable from the local variable.


### 11. static keyword
> In Java, static keyword is mainly used for memory management. We can apply with methods, variables, blocks and nested classes. Static keyword belong to the class than an instance of class. Static methods cannot use non-static data members or call any non-static method.


### 12. final keyword
> The final keyword is used to prevent modification, overriding and class inheritance depending on where it is applied.

# Object class: equals, hashCode, toString

### Object Class in Java
> Every class in java directly or indirectly inherits `Object` class. Because of `Object` class, every object gets methods like.

### equals()
> It is used to compare content of objects. 
```java
String s1 = new String("Rahul");
String s2 = new String("Rahul");

return s1.equals(s2);

```
### Why override equals() ?
> equals() is used to compare object contents. By default it compares references because Object class implementation checks memory locations. We override equals() when we want logical equality based on object data.

```java
@Override
public boolean equals(Object obj){

    if(this == obj)
        return true;

    if(obj == null)
        return false;

    Student other = (Student)obj;

    return this.id == other.id;
}
```

### hashCode()
> hashCode() returns an integer representation of an object and is used by hash-based collections for fast searching. Whenever equals() is overridden, hashCode() should also be overridden so that equal objects generate the same hash code.

```java

Student s1 = new Student(1);
Student s2 = new Student(1);

if s1.equals(s2) is true;

then,

s1.hashCode();
s2.hashCode();

must be same. But same hashCode does not guarantee equals is true, because collisions are possible.


@Override
public int hashCode() {
    return Integer.hashCode(id);
}

```

### toString()
> toString() provides a string representation of an object. By default it prints the class name and hash value. We override it to display meaningful object information for debugging and logging.

```java

// Default output would be - Student@4efbca5a


@Override
public String toString() {
    return "Student{id=" + id + "}";
}

Student s = new Student(1);

System.out.println(s);    // Output - Student{id=1}

```

