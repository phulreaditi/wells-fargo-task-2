package com.wellsfargo.counselor.entity;

import jakarta.persistence.*;

@Entity
public class Security {

    @Id
    @GeneratedValue()
    private long securityId;

    @Column(nullable = false)
    private String symbol;

    @Column(nullable = false)
    private String securityName;

    @Column(nullable = false)
    private String assetType;

    protected Security() {}

    public Security(String symbol, String securityName,
                    String assetType) {
        this.symbol = symbol;
        this.securityName = securityName;
        this.assetType = assetType;
    }

    public long getSecurityId() { return securityId; }

    public String getSymbol() { return symbol; }
    public void setSymbol(String symbol) { this.symbol = symbol; }

    public String getSecurityName() { return securityName; }
    public void setSecurityName(String securityName) {
        this.securityName = securityName;
    }

    public String getAssetType() { return assetType; }
    public void setAssetType(String assetType) {
        this.assetType = assetType;
    }
}