/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package library;

import java.util.ArrayList;

/**
 *
 * @author PC1
 */
public class Library {

    private ArrayList<User> users;//keeps users registered to the library
    private ArrayList<Transaction> transactions;//keeps the transactions performed (borrowing and refund)
    private ArrayList<ArrayList<Book>> shelves;//organizes books into shelves
    private static final int SHELF_CAPACİTY = 4;// the maximum capacity of each shelf (a fixed value)

    public Library() {
        users = new ArrayList<>();//the user list is created
        transactions = new ArrayList<>();//the transaction list is created
        shelves = new ArrayList<>();//the shelves list is created
        //10 empty shelves are created by default
        for (int i = 0; i < 10; i++) {
            shelves.add(new ArrayList<>());//each shelf is represented as an ArrayList<Book>
        }
    }

    public ArrayList<ArrayList<Book>> getShelves() {
        return shelves;
    }

    //used to add a new book to the library
    public boolean addBook(Book book, int copiesToAdd) {
        //check if the book already exists
        for (ArrayList<Book> shelf : shelves) {
            for (Book existingBook : shelf) {
                if (existingBook.getTitle().equals(book.getTitle()) && existingBook.getAuthor().equals(book.getAuthor())) {
                    //update the existing book's copies
                    System.out.println("Book '" + book.getTitle() + "' already exists. Updating copy count...");
                    existingBook.addCopies(copiesToAdd); //update copy count
                    redistributeCopies(existingBook); //redistribute copies across shelves
                    return true;
                }
            }
        }

        //if the book does not exist, add it as a new book
        int remainingCopies = copiesToAdd;
        for (ArrayList<Book> shelf : shelves) {
            if (remainingCopies <= 0) {
                break; //stop if all copies are added
            }
            while (shelf.size() < SHELF_CAPACİTY && remainingCopies > 0) {
                shelf.add(book);
                remainingCopies--;
            }
        }

        //if there are still remaining copies, create new shelves for them
        while (remainingCopies > 0) {
            ArrayList<Book> newShelf = new ArrayList<>();
            for (int i = 0; i < SHELF_CAPACİTY && remainingCopies > 0; i++) {
                newShelf.add(book);
                remainingCopies--;
            }
            shelves.add(newShelf);
        }

        System.out.println("Book '" + book.getTitle() + "' by " + book.getAuthor() + " has been added as a new book with " + copiesToAdd + " copies.");
        return false;
    }

    private void redistributeCopies(Book book) {
        //go through all the shelves and remove all existing copies of the specified book
        for (ArrayList<Book> shelf : shelves) { //browse all the shelves
            for (int i = 0; i < shelf.size(); i++) { //look at the books inside each shelf
                Book existingBook = shelf.get(i); //the current book is taken
                if (existingBook.getTitle().equals(book.getTitle()) && existingBook.getAuthor().equals(book.getAuthor())) {
                    //if the book title and author match, this book will be removed
                    shelf.remove(i);//take the book off the shelf
                    i--; //reduce the index because the size of the list will decrease due to deletion
                }
            }
        }

        //determine the total available copies of the book
        int remainingCopies = book.getAvailableCopies(); //the remaining number of copies of the book is taken

        //distribute copies Decently among the existing shelves
        for (ArrayList<Book> shelf : shelves) { //browse all the shelves
            if (remainingCopies <= 0) {
                break;//if there are no copies left to distribute, exit the loop
            }
            while (shelf.size() < SHELF_CAPACİTY && remainingCopies > 0) {
                //if there is empty space on the shelf and there are no copies left to distribute
                shelf.add(book); //add the book to the existing shelf 
                remainingCopies--;//reduce the number of copies distributed
            }
        }

        //if there are still any copies that have not been distributed, create new shelves and add October copies to these shelves
        while (remainingCopies > 0) {
            ArrayList<Book> newShelf = new ArrayList<>(); // Create a new shelf
            for (int i = 0; i < SHELF_CAPACİTY && remainingCopies > 0; i++) {
                //when placing books on the new shelf, make sure that the shelf does not exceed its capacity
                newShelf.add(book); //add the book to the new shelf 
                remainingCopies--; //reduce the number of copies distributed
            }
            shelves.add(newShelf);
        }
    }

    //used to register a new user in the library
    public void registerUser(User user) {
        //check if there is a user who has previously had the same email address
        for (User existingUser : users) {
            if (existingUser.getEmail().equals(user.getEmail())) {//if the email address matches
                System.out.println("User with this email already exist.");// //exit the method, no user is added
                return;//exit the method, no user is added
            }
        }
        //if there is no user with the same email address, the user is added to the list
        users.add(user);
        System.out.println("User registered succesfully.");
    }
    
    //used to enable a user to borrow books
    public boolean borrowBook(String email, String bookTitle) {
        User user = findUserByEmail(email); //the user is searched by email address
        Book book = findBookByTitle(bookTitle); //the book is searched by its title

        if (user == null || book == null) { //if the user or book cannot be found
            System.out.println("User or book not found."); //the error message is printed
            return false;
        }

      //it is checked whether the user can borrow the book or not
        if (user.borrowedBook(book)) { //if the borrowing is successful
            //remove one instance of the book from the shelves
            for (ArrayList<Book> shelf : shelves) {
                for (int i = 0; i < shelf.size(); i++) {
                    Book existingBook = shelf.get(i);
                    if (existingBook.getTitle().equals(book.getTitle()) && existingBook.getAuthor().equals(book.getAuthor())) {
                        shelf.remove(i); //remove one copy from the shelf
                        transactions.add(new Transaction(user, book, "Borrow")); // A new "Borrow" transaction is created and saved
                        System.out.println("Book '" + bookTitle + "' borrowed successfully.");
                        return true;
                    }
                }
            }
        }

        return false; //if the borrowing fails, the transaction returns as a failure
    }

    public boolean returnBook(String email, String bookTitle) {
        User user = findUserByEmail(email); //the user is searched by email address
        Book book = findBookByTitle(bookTitle); //the book is searched by its title

        if (user == null || book == null) { //if the user or book cannot be found
            System.out.println("User or book not found."); //the error message is printed
            return false;//the operation returns as unsuccessful
        }

       //the user is allowed to return the book
        user.returnBook(book);

        //add one instance of the book back to the shelves
        for (ArrayList<Book> shelf : shelves) {
            if (shelf.size() < SHELF_CAPACİTY) { //if there is empty space on the existing shelf
                shelf.add(book);//add the book to this shelf
                transactions.add(new Transaction(user, book, "Return"));//a new "Return" operation is created and saved
                System.out.println("Book '" + bookTitle + "' returned successfully.");
                return true;
            }
        }

       // if the existing shelves are full, create a new shelf and add the books here 
        ArrayList<Book> newShelf = new ArrayList<>();
        newShelf.add(book);
        shelves.add(newShelf);
        transactions.add(new Transaction(user, book, "Return")); //a new "Return" operation is created and saved
        System.out.println("Book '" + bookTitle + "' returned successfully and placed in a new shelf.");
        return true;
    }

    // a special helper method used to find a user by email address
    private User findUserByEmail(String email) {
        for (User user : users) {// navigates  between all users
            if (user.getEmail().equals(email)) { //if the email address matches
                return user; //the corresponding user is returned
            }
        }
        return null; //if the user is not found, it returns null
    }

    // a special auxiliary method used to find a book by book title
    private Book findBookByTitle(String title) {
        for (ArrayList<Book> shelf : shelves) {//navigates between the entire shelves
            for (Book book : shelf) {//navigates between the books on each shelf
                if (book.getTitle().equals(title)) {//if the title matches
                    return book;//the corresponding book is returned
                }
            }
        }
        return null;//if the book is not found, it returns null
    }

    //prints all the books in the library on the screen
    public void displayBooks() {
        for (ArrayList<Book> shelf : shelves) {//navigates between the entire shelves
            for (Book book : shelf) {//navigates between the books on each shelf
                System.out.println(book);//book information is printed on the screen
            }
        }
    }
    //prints all transaction operations on the screen
    public void displayTransactions() {
        for (Transaction transaction : transactions) {
            System.out.println(transaction);
        }
    }
   //display all shelves
    public void displayShelves() {
        for (int i = 0; i < shelves.size(); i++) {
            System.out.println("Shelf " + (i + 1) + ": " + shelves.get(i).size() + " books");
        }
    }
   //display all borrowed books of user
    public void displayBorrowedBooks(String email) {
        User user = findUserByEmail(email); //find the user by email
        if (user == null) {
            System.out.println("User not found.");
            return;
        }

        //display the borrowed books
        System.out.println("Books borrowed by " + user.getName() + ":");
        boolean hasBorrowedBooks = false;
        for (Transaction transaction : transactions) {
            if (transaction.getUser().getEmail().equals(email) && transaction.getTransactionType().equals("Borrow")) {
                System.out.println(transaction.getBook().getTitle() + " by " + transaction.getBook().getAuthor());
                hasBorrowedBooks = true;
            }
        }

        if (!hasBorrowedBooks) {
            System.out.println("No books borrowed.");
        }
    }

}
