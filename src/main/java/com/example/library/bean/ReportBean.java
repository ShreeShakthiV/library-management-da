package com.example.library.bean;

import com.example.library.dao.TransactionDAO;
import com.example.library.entity.Transaction;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.RequestScoped;
import java.util.List;

@ManagedBean(name = "reportBean")
@RequestScoped
public class ReportBean {

    public List<Transaction> getIssuedBooks() {
        return new TransactionDAO().getIssuedTransactions();
    }

    public List<Transaction> getOverdueBooks() {
        return new TransactionDAO().getOverdueTransactions();
    }

    public List<Transaction> getReturnedBooks() {
        return new TransactionDAO().getReturnedTransactions();
    }

    public List<Transaction> getAllTransactions() {
        return new TransactionDAO().getAllTransactions();
    }
}