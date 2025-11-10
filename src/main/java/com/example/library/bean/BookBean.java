package com.example.library.bean;

import com.example.library.dao.BookDAO;
import com.example.library.entity.Book;

import javax.faces.application.FacesMessage;
import javax.faces.bean.ManagedBean;
import javax.faces.bean.RequestScoped;
import javax.faces.context.FacesContext;
import java.util.List;

@ManagedBean(name = "bookBean")
@RequestScoped
public class BookBean {
    private String title;
    private String author;
    private String isbn;

    public String addBook() {
        Book book = new Book(title, author, isbn);
        new BookDAO().save(book);
        
        FacesContext.getCurrentInstance().addMessage(null, 
            new FacesMessage(FacesMessage.SEVERITY_INFO, 
                "Success!", 
                "Book '" + title + "' added successfully!"));
        
        
        title = "";
        author = "";
        isbn = "";
        
        return null; 
    }

    public List<Book> getAllBooks() {
        return new BookDAO().getAllBooks();
    }

    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }
}