package com.wellsfargo.counselor.entity;

import jakarta.persistence.*;

@Entity
public class Transaction {

    @Id
    @GeneratedValue()
    private long transactionId;

    @ManyToOne
    private Account account;

    @ManyToOne
    private Security security;

    @Column(nullable = false)
    private String transactionType;

    @Column(nullable = false)
    private double quantity;

    @Column(nullable = false)
    private double price;

    @Column(nullable = false)
    private String transactionDate;

    protected Transaction() {}

    public Transaction(Account account, Security security,
                       String transactionType,
                       double quantity,
                       double price,
                       String transactionDate) {
        this.account = account;
        this.security = security;
        this.transactionType = transactionType;
        this.quantity = quantity;
        this.price = price;
        this.transactionDate = transactionDate;
    }

    public long getTransactionId() { return transactionId; }

    public Account getAccount() { return account; }
    public void setAccount(Account account) {
        this.account = account;
    }

    public Security getSecurity() { return security; }
    public void setSecurity(Security security) {
        this.security = security;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType;
    }

    public double getQuantity() { return quantity; }
    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }

    public double getPrice() { return price; }
    public void setPrice(double price) {
        this.price = price;
    }

    public String getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(String transactionDate) {
        this.transactionDate = transactionDate;
    }
}