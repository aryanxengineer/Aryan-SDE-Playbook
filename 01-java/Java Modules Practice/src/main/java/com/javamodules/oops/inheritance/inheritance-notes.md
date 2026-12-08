# Inheritance: super, constructor chaining

### What is inheritance ?
> Inheritance is an OOP feature that allows one class to inherit fields and methods from another class, promoting code reuse 

```Java

class Animal {

    void eat(){
        System.out.println("Eating");
    }
}

class Dog extends Animal {

    void bark(){
        System.out.println("Barking");
    }
}

```

### What is Super keyword ? 
> Super refers to parent class object.

- Access parent variable
- Access parent methods
- Call parent constructor

### Constructor chaining
> Calling one constructor from another constructor is called constructor chaining. Java ensures constructor executes from parent to child. Important thing is first statement inside constuctor must be super() or this(). Not both of them together.