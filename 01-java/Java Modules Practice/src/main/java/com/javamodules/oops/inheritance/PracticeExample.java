package com.javamodules.oops.inheritance;

public class PracticeExample {
    
}

// Super keyword

// Access parent variable

class Animal{

    Animal(){
        System.out.println("Animal Constructor");
    }

    String color = "White";

    void show(){
        System.out.println("Animal");
    }
}

class Dog extends Animal{

    String color = "Black";

    void printColor(){

        System.out.println(this.color);
        System.out.println(super.color);
    }
}


// Access parent method
class Cat extends Animal{

    void show(){

        System.out.println("Cat");
    }

    void display(){

        show();
        super.show();
    }
}

// Call parent constructor

class Goat extends Animal{

    Goat(){
        super();
        System.out.println("Goat Constructor");
    }
}