package com.example.library.bean;

import com.example.library.dao.BookDAO;
import com.example.library.dao.TransactionDAO;
import com.example.library.entity.Book;
import com.example.library.entity.Transaction;

import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.RequestScoped;
import javax.faces.context.FacesContext;
import java.util.Date;
import java.util.List;

@ManagedBean(name = "returnBookBean")
@RequestScoped
public class ReturnBookBean {
    private int transactionId;

    public String returnBook() {
        TransactionDAO transactionDAO = new TransactionDAO();
        BookDAO bookDAO = new BookDAO();

        Transaction transaction = transactionDAO.getAllTransactions()
            .stream()
            .filter(t -> t.getId() == transactionId && "ISSUED".equals(t.getStatus()))
            .findFirst()
            .orElse(null);

        if (transaction == null) {
            FacesContext.getCurrentInstance().addMessage(null, 
                new FacesMessage(FacesMessage.SEVERITY_ERROR, "Invalid Transaction", ""));
            return null; 
        }

        
        Date returnDate = new Date();
        transaction.setReturnDate(returnDate);
        transaction.setStatus("RETURNED");
        transactionDAO.update(transaction);

        
        Book book = transaction.getBook();
        book.setAvailable(true);
        bookDAO.update(book);

        
        String message = "Book '" + book.getTitle() + "' returned successfully!";
        if (returnDate.after(transaction.getDueDate())) {
            message += " (Note: This book was overdue)";
            FacesContext.getCurrentInstance().addMessage(null, 
                new FacesMessage(FacesMessage.SEVERITY_WARN, "Returned (Overdue)", message));
        } else {
            FacesContext.getCurrentInstance().addMessage(null, 
                new FacesMessage(FacesMessage.SEVERITY_INFO, "Success!", message));
        }

        
        transactionId = 0;

        return null; 
    }

    public List<Transaction> getIssuedTransactions() {
        return new TransactionDAO().getIssuedTransactions();
    }

    
    public int getTransactionId() { return transactionId; }
    public void setTransactionId(int transactionId) { this.transactionId = transactionId; }
}