package org.example;

public class Student {
    private int age ;
    public Student (){
        System.out.println("student is created");
    }
    public int getAge(){
        return age ;
    }

    public void setAge(int age){
        this.age = age ;
    }

    public void show (){
        System.out.println("In show method");
    }
}
