package com.javamodules.fundamentals;

public class JavaFundamental {
    
}


// Object class and their methods

class Student {

    int id;

    Student(int id){
        this.id = id;
    }

    @Override
    public boolean equals(Object obj){

        if(this == obj)
            return true;

        if(obj == null)
            return false;

        Student other = (Student) obj;

        return this.id == other.id;
    }

    @Override
    public int hashCode(){
        return Integer.hashCode(id);
    }

    @Override
    public String toString(){
        return "Student{id=" + id + "}";
    }
}