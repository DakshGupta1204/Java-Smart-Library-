import java.util.Scanner;
import com.library.model.Book;
import com.library.model.user.Student;
import com.library.model.user.Teacher;
import com.library.model.user.User;
import com.library.repository.Repository;

import java.util.ArrayList;
import java.util.List;

// List is an interface , it describes what u can do , ordered collection , you can add delete iterate and get by index , does not say how element is stored , how resizing happens, how memory is managed

// ArrayList is a class , implements list , uses a dynamic array , grows automatically

public static void main(String[] args){
    Scanner sc = new Scanner(System.in);


    boolean running = true;

    // I care that this is a list I don't care which list implementation it is
    // in future u can change the new ArrayList<> to LinkedList<> or anything and the rest of the code remains same without any worry

//    List<Book> books = new ArrayList<>();
    Repository<Book> books = new Repository<>();
    User user1 = new Student(1,"ABC");
    User user2 = new Teacher(2,"XYZ");

    //final for a class like final class User means that no class can extend it, no inheritance allowed

    while(running){
        System.out.println("1. Add Book");
        System.out.println("2. View Book");
        System.out.println("3. Exit");
        System.out.println("4. Enter your choice: ");

        int choice = sc.nextInt();

        switch(choice){
            case 1:
                System.out.println("Enter the book id: ");
                int id = sc.nextInt();
                sc.nextLine();
                System.out.println("Enter the book name: ");
                String title = sc.nextLine();
                System.out.println("Enter the author name: ");
                String author = sc.nextLine();

                try{
                    Book newBook = new Book(id,title,author);
                    books.add(newBook);
                    System.out.println("Book added: "+ newBook.getTitle());
                }catch(IllegalArgumentException e){
                    System.out.println("Error: "+ e.getMessage());
                }

                break;
            case 2:
                if(books.isEmpty()){
                    System.out.println("No books available !");
                }
                else{
                    System.out.println("------ Library Books -------");

                    List<Book> availableBooks = books.find(Book::getAvailability); // => method reference no lambdas needed when signature matches
                    availableBooks.stream()
                            .map(Book::getTitle)
                            .forEach(System.out::println);
                }
                break;
            case 3:
                System.out.println("Exiting..");
                running = false;
                sc.close();
                break;
            default:
                System.out.println("Invalid choice");
        }
    }

     // good practice as scanner uses computer resources, prevents accidental future reads
}
