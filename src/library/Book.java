/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package library;

public class Book {

    private String title;
    private String author;
    private int availableCopies;
    private int totalCopies;

    //constructor - When a Book object is created, it receives the title, the author, and the total number of copies.
    //also equalizes the number of available copies to the total number of copies.
    public Book(String title, String author, int totalCopies) {
        if (totalCopies <= 0) {
            System.out.println("Total copies must be greater than 0.");
        }
        this.title = title;
        this.author = author;
        this.totalCopies = totalCopies;
        this.availableCopies = totalCopies;//the number of copies available is equal to the total number of copies initially.
    }

    public String getTitle() {//the get method that returns the book title
        return title;
    }

    public String getAuthor() {//the getter method that returns the author
        return author;
    }

    public int getAvailableCopies() {//the getter method that returns availableCopies
        return availableCopies;
    }
    
    
    //the method that performs the process of borrowing the book
    // if there are existing copies, it reduces the number of existing copies by one.
    public void borrowBook() {
        if (availableCopies > 0) {
            availableCopies--;
        } else {
            System.out.println("No copies available to borrow.");
        }
    }

    //the method that performs the process of returning the book
    //if it does not exceed the total number of copies, it increases the number of available copies by one.
    public void returnBook() {
        if (availableCopies < totalCopies) {
            availableCopies++;
        } else {
            System.out.println("All copies are already in the library.");
        }
    }

    
    //the method that performs the process of adding new copies
    //increases both the total number of copies and the number of available copies.
    public void addCopies(int newCopies) {
        if (newCopies <= 0) {
            System.out.println("Number of copies to add must be greater than 0.");
        }
        totalCopies += newCopies;
        availableCopies += newCopies;
    }

    public void removeCopies(int copiesToRemove) {
        if (copiesToRemove <= 0) {
            System.out.println("Number of copies to remove must be greater than 0.");
        }
        if (copiesToRemove > availableCopies) {
            System.out.println("Cannot remove more copies than available.");
        }
        totalCopies -= copiesToRemove;
        availableCopies -= copiesToRemove;
    }
     //the overridden toString method for the text representation of the /book object
    @Override
    public String toString() {
        return title + "," + author + "," + availableCopies + "copies available.";
    }

}
