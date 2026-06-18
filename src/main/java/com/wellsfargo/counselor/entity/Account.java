package com.wellsfargo.counselor.entity;

import jakarta.persistence.*;

@Entity
public class Account {

    @Id
    @GeneratedValue()
    private long accountId;

    @ManyToOne
    private Portfolio portfolio;

    @Column(nullable = false)
    private String accountNumber;

    @Column(nullable = false)
    private String accountType;

    protected Account() {}

    public Account(Portfolio portfolio, String accountNumber,
                   String accountType) {
        this.portfolio = portfolio;
        this.accountNumber = accountNumber;
        this.accountType = accountType;
    }

    public long getAccountId() { return accountId; }

    public Portfolio getPortfolio() { return portfolio; }
    public void setPortfolio(Portfolio portfolio) {
        this.portfolio = portfolio;
    }

    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) {
        this.accountNumber = accountNumber;
    }

    public String getAccountType() { return accountType; }
    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }
}
