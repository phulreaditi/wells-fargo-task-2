package com.wellsfargo.counselor.entity;

import jakarta.persistence.*;

@Entity
public class Portfolio {

    @Id
    @GeneratedValue()
    private long portfolioId;

    @ManyToOne
    private Client client;

    @Column(nullable = false)
    private String portfolioName;

    @Column(nullable = false)
    private String objective;

    protected Portfolio() {}

    public Portfolio(Client client, String portfolioName, String objective) {
        this.client = client;
        this.portfolioName = portfolioName;
        this.objective = objective;
    }

    public long getPortfolioId() { return portfolioId; }

    public Client getClient() { return client; }
    public void setClient(Client client) { this.client = client; }

    public String getPortfolioName() { return portfolioName; }
    public void setPortfolioName(String portfolioName) {
        this.portfolioName = portfolioName;
    }

    public String getObjective() { return objective; }
    public void setObjective(String objective) { this.objective = objective; }
}