package com.example.library.bean;

import com.example.library.dao.BookDAO;
import com.example.library.dao.MemberDAO;
import com.example.library.dao.TransactionDAO;
import com.example.library.entity.Book;
import com.example.library.entity.Member;
import com.example.library.entity.Transaction;

import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.RequestScoped;
import javax.faces.context.FacesContext;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

@ManagedBean(name = "issueBookBean")
@RequestScoped
public class IssueBookBean {
    private int bookId;
    private int memberId;
    private int daysToReturn = 14; 

    public String issueBook() {
        BookDAO bookDAO = new BookDAO();
        MemberDAO memberDAO = new MemberDAO();
        TransactionDAO transactionDAO = new TransactionDAO();

        Book book = bookDAO.findById(bookId);
        Member member = memberDAO.findById(memberId);

        if (book == null || member == null) {
            FacesContext.getCurrentInstance().addMessage(null, 
                new FacesMessage(FacesMessage.SEVERITY_ERROR, "Invalid Book or Member", ""));
            return null; 
        }

        if (!book.isAvailable()) {
            FacesContext.getCurrentInstance().addMessage(null, 
                new FacesMessage(FacesMessage.SEVERITY_ERROR, "Book is not available", ""));
            return null; 
        }

        
        Transaction transaction = new Transaction();
        transaction.setBook(book);
        transaction.setMember(member);
        transaction.setIssueDate(new Date());
        
        
        Calendar cal = Calendar.getInstance();
        cal.add(Calendar.DAY_OF_MONTH, daysToReturn);
        transaction.setDueDate(cal.getTime());
        transaction.setStatus("ISSUED");

        transactionDAO.save(transaction);

        
        book.setAvailable(false);
        bookDAO.update(book);

        FacesContext.getCurrentInstance().addMessage(null, 
            new FacesMessage(FacesMessage.SEVERITY_INFO, 
                "Success!", 
                "Book issued successfully! Due date: " + cal.getTime()));

        
        bookId = 0;
        memberId = 0;

        return null; 
    }

    public List<Book> getAvailableBooks() {
        return new BookDAO().getAvailableBooks();
    }

    public List<Member> getAllMembers() {
        return new MemberDAO().getAllMembers();
    }

    
    public int getBookId() { return bookId; }
    public void setBookId(int bookId) { this.bookId = bookId; }

    public int getMemberId() { return memberId; }
    public void setMemberId(int memberId) { this.memberId = memberId; }

    public int getDaysToReturn() { return daysToReturn; }
    public void setDaysToReturn(int daysToReturn) { this.daysToReturn = daysToReturn; }
}