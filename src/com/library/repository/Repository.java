package com.library.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

// T => placeholder type, decided at compile time
public class Repository<T> {
    private final List<T> items = new ArrayList<>();
    public void add(T item){
        items.add(item);
    }
    public List<T> getAll(){
        return List.copyOf(items); // defensive copy =>
    }
    public boolean isEmpty(){
        return items.isEmpty();
    }

    public List<T> find(Predicate<T> condition){ // => functional interface that predicate thing
        return items.stream()
                .filter(condition)
                .toList();
    }
}

// Provides safety
// without
// Object obj = repo.get(0);
// Book book = (Book) obj; => risky
// with
// Book book = repo.getAll().get(0); => this is safe

//        List list = new ArrayList(); // raw type (danger)
//        list.add(new Book(...));
//        list.add("Hello");           // allowed 😱
//
//        Object obj = list.get(1);    // "Hello"
//        Book book = (Book) obj;      // 💥 BOOM


//Generics
//        List<Book> list = new ArrayList<>();
//        list.add(new Book(...));
//        list.add("Hello"); // ❌ compile-time error
