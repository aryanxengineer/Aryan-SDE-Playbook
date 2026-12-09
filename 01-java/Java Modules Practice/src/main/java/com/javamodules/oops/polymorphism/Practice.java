package com.javamodules.oops.polymorphism;

public class Practice {
    
}


// Example for method overriding
class Animal {
    void sound () {
        System.out.println("Animal sound");
    }
}

class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Dog sound");
    }
}


// Example for method overloading 
class Calculator {
    int add (int a, int b) {
        return a + b;
    }

    int add (int a, int b, int c) {
        return a + b + c;
    }
}
