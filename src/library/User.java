/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package library;

import java.util.ArrayList;

/**
 *
 * @author PC1
 */
public class User {

    private String name;
    private String email;
    private ArrayList<Book> borrowedBooks;//an ArrayList that stores books that the user has borrowed
    private static final int MAX_BORROW_LİMIT = 3;

    public User(String name, String email) {
        this.name = name;
        this.email = email;
        this.borrowedBooks = new ArrayList<>();//creates an empty list for books that the user has borrowed
    }

    public String getName() {//the  method that returns the user's name
        return name;
    }

    public String getEmail() {//the  method that returns the user's email
        return email;
    }

    public ArrayList<Book> getBorrowedBooks() {//the method that returns the list of books that the user has borrowed
        return borrowedBooks;
    }

    //a method that allows the user to borrow a book
    //if the user is not at the maximum limit and there is an existing copy of the book, the book is borrowed.
    public boolean borrowedBook(Book book) {
        if (borrowedBooks.size() < MAX_BORROW_LİMIT && book.getAvailableCopies() > 0) {
            borrowedBooks.add(book);
            book.borrowBook();
            return true;
        } else {
            System.out.println("Cannot borrow book.Either limit reached or no copies available.");
            return false;
        }
    }

    //a method that allows the user to return a book
    public void returnBook(Book book) {
        if (borrowedBooks.remove(book)) {//if the book is removed from the borrowedBooks list
            book.returnBook();//increases the number of available copies of the book
        } else {
            System.out.println("This book was not borrowed by the user");
        }
    }

    @Override
    public String toString() {
        return name + "(" + email + ")";
    }

}

