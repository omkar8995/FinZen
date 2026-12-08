package com.finzen.loan.model;

import jakarta.persistence.*;

@Entity
@Table(name = "loan_schemes")
public class LoanScheme {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String schemeCode;

    private String name;
    private String category; // PERSONAL, HOME, BUSINESS, VEHICLE, EMI_CARD
    private double minAmount;
    private double maxAmount;
    private double annualInterestRate; // e.g., 10.5
    private int minTenureMonths;
    private int maxTenureMonths;
    private double processingFeePercent;
    private int minCibilRequired;
    private String highlightBadge;
    private String description;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getSchemeCode() { return schemeCode; }
    public void setSchemeCode(String schemeCode) { this.schemeCode = schemeCode; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public double getMinAmount() { return minAmount; }
    public void setMinAmount(double minAmount) { this.minAmount = minAmount; }

    public double getMaxAmount() { return maxAmount; }
    public void setMaxAmount(double maxAmount) { this.maxAmount = maxAmount; }

    public double getAnnualInterestRate() { return annualInterestRate; }
    public void setAnnualInterestRate(double annualInterestRate) { this.annualInterestRate = annualInterestRate; }

    public int getMinTenureMonths() { return minTenureMonths; }
    public void setMinTenureMonths(int minTenureMonths) { this.minTenureMonths = minTenureMonths; }

    public int getMaxTenureMonths() { return maxTenureMonths; }
    public void setMaxTenureMonths(int maxTenureMonths) { this.maxTenureMonths = maxTenureMonths; }

    public double getProcessingFeePercent() { return processingFeePercent; }
    public void setProcessingFeePercent(double processingFeePercent) { this.processingFeePercent = processingFeePercent; }

    public int getMinCibilRequired() { return minCibilRequired; }
    public void setMinCibilRequired(int minCibilRequired) { this.minCibilRequired = minCibilRequired; }

    public String getHighlightBadge() { return highlightBadge; }
    public void setHighlightBadge(String highlightBadge) { this.highlightBadge = highlightBadge; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
