package library;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.Date;

/**
 *
 * @author PC1
 */
public class Transaction {

    private User user;
    private Book book;
    private String transactionType;
    private Date transactionDate;//keeps the date and time when the transaction was made/

    
    //the constructor method of the transaction class. When a transaction is created, user, book, and transaction type information is retrieved.
    public Transaction(User user, Book book, String transactionType) {
        this.user = user;
        this.book = book;
        this.transactionType = transactionType;//transaction type: "Borrow" or "Return"
        this.transactionDate = new Date();//automatically sets the transaction date and time to the current time
    }

    public User getUser() {//the  method that provides access to user information
        return user;
    }

    public Book getBook() {//the  method that provides access to book information
        return book;
    }

    public String getTransactionType() {//the  method that provides access to transaction type
        return transactionType;
    }

    public Date getTransactionDate() {//the  method that provides access to transaction type
        return transactionDate;
    }

    @Override
    public String toString() {
        return transactionType + "-" + book.getTitle() + "by" + user.getName() + "on" + transactionDate;
    }

}
