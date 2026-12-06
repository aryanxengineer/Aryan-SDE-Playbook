package com.javamodules.oops.abstraction;

public class Interfaces {
    
}

// Interface example

interface Vehicle {

    void start();
}

class Car implements Vehicle {

    public void start() {
        System.out.println("Car Started");
    }
}


// Interface example

interface Payment {
    void pay();
}

class Upi implements Payment {

    @Override 
    public void pay() {
        System.out.println("payment via upi");
    }
}

class Paytm implements Payment {

    @Override 
    public void pay() {
        System.out.println("payment via paytm");
    }
}

class PhonePay implements Payment {

    @Override 
    public void pay() {
        System.out.println("payment via phone pay");
    }
}