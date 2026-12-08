package com.finzen.loan.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "emi_installments")
public class EmiInstallment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "loan_application_id")
    private LoanApplication loanApplication;

    private int installmentNumber;
    private LocalDate dueDate;
    private double emiAmount;
    private double principalComponent;
    private double interestComponent;
    private double remainingBalance;

    private String paymentStatus = "DUE"; // DUE, PAID
    private LocalDate paidDate;
    private String transactionRef;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LoanApplication getLoanApplication() { return loanApplication; }
    public void setLoanApplication(LoanApplication loanApplication) { this.loanApplication = loanApplication; }

    public int getInstallmentNumber() { return installmentNumber; }
    public void setInstallmentNumber(int installmentNumber) { this.installmentNumber = installmentNumber; }

    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }

    public double getEmiAmount() { return emiAmount; }
    public void setEmiAmount(double emiAmount) { this.emiAmount = emiAmount; }

    public double getPrincipalComponent() { return principalComponent; }
    public void setPrincipalComponent(double principalComponent) { this.principalComponent = principalComponent; }

    public double getInterestComponent() { return interestComponent; }
    public void setInterestComponent(double interestComponent) { this.interestComponent = interestComponent; }

    public double getRemainingBalance() { return remainingBalance; }
    public void setRemainingBalance(double remainingBalance) { this.remainingBalance = remainingBalance; }

    public String getPaymentStatus() { return paymentStatus; }
    public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }

    public LocalDate getPaidDate() { return paidDate; }
    public void setPaidDate(LocalDate paidDate) { this.paidDate = paidDate; }

    public String getTransactionRef() { return transactionRef; }
    public void setTransactionRef(String transactionRef) { this.transactionRef = transactionRef; }
}
