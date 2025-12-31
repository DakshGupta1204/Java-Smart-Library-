package com.library.model.user;

public class Student extends User{
    public Student(int id,String name){
        super(id,name);
        // super is parent child relationship, immediate parent class object
        // super() calling parent class constructor

    }

    @Override
    public int getBorrowLimit(){
        return 2;
    }
}
