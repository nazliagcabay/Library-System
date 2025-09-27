/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package library;

import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author PC1
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {

        Library library = new Library();
        Scanner scanner = new Scanner(System.in);

        // an infinity that serves to get input from the user by showing a continuous menu
        // starting the loop
        while (true) {
           // show the user the menu options
            System.out.println("Library Management System:");
            System.out.println("1. Add a New Book");
            System.out.println("2. Register a New User");
            System.out.println("3. Borrow a Book");
            System.out.println("4. Return a Book");
            System.out.println("5. Display All Books");
            System.out.println("6. View Transactions");
            System.out.println("7. Show Shelves");
            System.out.println("8. View Borrowed Books");
            System.out.println("9. Exit");
            System.out.print("Choose an option: ");

           // waiting for the user to enter an option from the menu
            int choice = scanner.nextInt(); 
            scanner.nextLine(); // used to clear the remaining space from the enter key
            System.out.println("You chose option: " + choice);

           // performing different operations according to the user's choice
            switch (choice) {
                case 1: // option to add books
                    System.out.println("Option 1: Add a New Book");
                    System.out.print("Enter Book Title: ");
                    String title = scanner.nextLine(); // the book title is taken from the user
                    System.out.print("Enter Author: ");
                    String author = scanner.nextLine(); // the book author is taken from the user
                    System.out.print("Enter Total Copies to Add: ");
                    int copiesToAdd = scanner.nextInt();
                    scanner.nextLine();// Cleaning

                   // call addBook directly and manage the process in the Library
                    library.addBook(new Book(title, author, copiesToAdd), copiesToAdd);
                    break;

                case 2: // user registration option
                    System.out.println("Option 2: Register a New User");
                    System.out.print("Enter User Name: ");
                    String name = scanner.nextLine(); // the user name is taken
                    System.out.print("Enter User Email: ");
                    String email = scanner.nextLine(); /// the user's email address is received
                    library.registerUser(new User(name, email)); // the new user is registered in the library
                    System.out.println("User registered successfully.");
                    break;

                case 3: // option to borrow books
                    System.out.println("Option 3: Borrow a Book");
                    System.out.print("Enter User Email: ");
                    email = scanner.nextLine(); // the user's email address is received
                    System.out.print("Enter Book Title: ");
                    title = scanner.nextLine();// the title of the book to be borrowed is taken
                    library.borrowBook(email, title); // the borrowing process is performed
                    break;

                case 4:// option to return books
                    System.out.println("Option 4: Return a Book");
                    System.out.print("Enter User Email: ");
                    email = scanner.nextLine(); // the user's email address is received
                    System.out.print("Enter Book Title: ");
                    title = scanner.nextLine(); // the title of the book to be returned is taken
                    library.returnBook(email, title);// the refund process is performed
                    break;

                case 5: // option to list all books
                    System.out.println("Option 5: Display All Books");
                    library.displayBooks(); // all the books in the library are displayed
                    break;

                case 6:// option to view all transactions
                    System.out.println("Option 6: View Transactions");
                    library.displayTransactions(); // the transaction operations are displayed
                    break;
                case 7:// Option to view the shelves
                    System.out.println("Option 7: Display Shelves");
                    ArrayList<ArrayList<Book>> shelves = library.getShelves(); // Get the shelves
                    for (int i = 0; i < shelves.size(); i++) {
                        System.out.print("Shelf " + (i + 1) + ": ");
                        if (shelves.get(i).isEmpty()) {//space control
                            System.out.println("Empty");
                        } else {
                            for (Book book : shelves.get(i)) {
                                System.out.print(book.getTitle() + " by " + book.getAuthor() + " | ");
                            }
                            System.out.println(); // Move to the new line
                        }
                    }
                    break;
                case 8: //view borrowed books
                    System.out.println("Option 8: View Borrowed Books");
                    System.out.print("Enter User Email: ");
                    email = scanner.nextLine();
                    library.displayBorrowedBooks(email);
                    break;

                case 9: // Exit the program
                    System.out.println("Option 9: Exiting the program.");
                    scanner.close();
                    return; // Exit the program

                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }
    }
}
