package com.library.model;

import com.library.model.behavior.Borrowable;

public class Book implements Borrowable {
    private final int id;
    private final String title;
    private final String author;
    private boolean isAvailable;

    //constructor

    public Book(int id, String title, String author){

        if(id <= 0){
            throw new IllegalArgumentException("Book id must be positive!!");
        }

        if(title == null || title.trim().isEmpty()){
            throw new IllegalArgumentException("Book title cannot be empty!!");
        }

        if(author == null || author.trim().isEmpty()){
            throw new IllegalArgumentException("Book title cannot be empty!!");
        }

        this.id = id;
        this.title = title;
        this.author = author;
        this.isAvailable = true;
    }
    @Override
    public void borrow(){
        if(!isAvailable){
            throw new IllegalStateException("Book already borrowed!!");
        }
        isAvailable = false;
    }

    @Override
    public void giveBack(){
        if(isAvailable){
            throw new IllegalStateException("Book is not borrowed!!");
        }
        isAvailable = true;
    }
    public int getId(){
        return id;
    }

    public String getTitle(){
        return title;
    }

    public String getAuthor(){
        return author;
    }

    public boolean getAvailability(){
        return isAvailable;
    }

    public void markAsBorrowed(){
        isAvailable = false;
    }

    public void markAsAvailable(){
        isAvailable = true;
    }
}
