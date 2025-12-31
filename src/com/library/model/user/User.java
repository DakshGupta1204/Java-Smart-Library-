package com.library.model.user;

import com.library.model.behavior.Borrowable;

public class User {

    //accessible to subclasses  => protected

    protected int id;
    protected String name;
    protected int borrowCount;

    public User(int id,String name){
        this.id = id;
        this.name = name;
        this.borrowCount = 0;
    }

    public int getBorrowLimit(){
        return 0;
    }

    public boolean canBorrow(){
        return borrowCount < getBorrowLimit();
    }

    public void borrowBook(){
        borrowCount++;
    }

    public void returnBook(){
        borrowCount--;
    }

    public void borrowItem(Borrowable item){
        if(!canBorrow()){
            throw new IllegalStateException("Borrow Limit Reached !!");
        }
        item.borrow();
        borrowBook();
    }

}
