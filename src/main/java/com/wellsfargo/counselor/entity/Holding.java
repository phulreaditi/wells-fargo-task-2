package com.wellsfargo.counselor.entity;

import jakarta.persistence.*;

@Entity
public class Holding {

    @Id
    @GeneratedValue()
    private long holdingId;

    @ManyToOne
    private Account account;

    @ManyToOne
    private Security security;

    @Column(nullable = false)
    private double quantity;

    @Column(nullable = false)
    private double averageCost;

    protected Holding() {}

    public Holding(Account account, Security security,
                   double quantity, double averageCost) {
        this.account = account;
        this.security = security;
        this.quantity = quantity;
        this.averageCost = averageCost;
    }

    public long getHoldingId() { return holdingId; }

    public Account getAccount() { return account; }
    public void setAccount(Account account) { this.account = account; }

    public Security getSecurity() { return security; }
    public void setSecurity(Security security) {
        this.security = security;
    }

    public double getQuantity() { return quantity; }
    public void setQuantity(double quantity) {
        this.quantity = quantity;
    }

    public double getAverageCost() { return averageCost; }
    public void setAverageCost(double averageCost) {
        this.averageCost = averageCost;
    }
}