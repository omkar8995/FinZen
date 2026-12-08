package com.finzen.loan.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "loan_applications")
public class LoanApplication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String applicationRef;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private UserAccount applicant;

    @ManyToOne
    @JoinColumn(name = "scheme_id")
    private LoanScheme scheme;

    private double principalAmount;
    private double annualInterestRate;
    private int tenureMonths;
    private double monthlyEmi;
    private double totalInterest;
    private double totalPayable;
    private double processingFee;
    private double disbursalAmount;

    private String employmentType; // SALARIED, SELF_EMPLOYED
    private double applicantMonthlyIncome;
    private int applicantCibilScore;
    private String loanPurpose;

    // PENDING_REVIEW, APPROVED, REJECTED, DISBURSED, CLOSED
    private String status = "PENDING_REVIEW";
    private String adminRemarks;
    private LocalDateTime appliedAt = LocalDateTime.now();
    private LocalDateTime decisionAt;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getApplicationRef() { return applicationRef; }
    public void setApplicationRef(String applicationRef) { this.applicationRef = applicationRef; }

    public UserAccount getApplicant() { return applicant; }
    public void setApplicant(UserAccount applicant) { this.applicant = applicant; }

    public LoanScheme getScheme() { return scheme; }
    public void setScheme(LoanScheme scheme) { this.scheme = scheme; }

    public double getPrincipalAmount() { return principalAmount; }
    public void setPrincipalAmount(double principalAmount) { this.principalAmount = principalAmount; }

    public double getAnnualInterestRate() { return annualInterestRate; }
    public void setAnnualInterestRate(double annualInterestRate) { this.annualInterestRate = annualInterestRate; }

    public int getTenureMonths() { return tenureMonths; }
    public void setTenureMonths(int tenureMonths) { this.tenureMonths = tenureMonths; }

    public double getMonthlyEmi() { return monthlyEmi; }
    public void setMonthlyEmi(double monthlyEmi) { this.monthlyEmi = monthlyEmi; }

    public double getTotalInterest() { return totalInterest; }
    public void setTotalInterest(double totalInterest) { this.totalInterest = totalInterest; }

    public double getTotalPayable() { return totalPayable; }
    public void setTotalPayable(double totalPayable) { this.totalPayable = totalPayable; }

    public double getProcessingFee() { return processingFee; }
    public void setProcessingFee(double processingFee) { this.processingFee = processingFee; }

    public double getDisbursalAmount() { return disbursalAmount; }
    public void setDisbursalAmount(double disbursalAmount) { this.disbursalAmount = disbursalAmount; }

    public String getEmploymentType() { return employmentType; }
    public void setEmploymentType(String employmentType) { this.employmentType = employmentType; }

    public double getApplicantMonthlyIncome() { return applicantMonthlyIncome; }
    public void setApplicantMonthlyIncome(double applicantMonthlyIncome) { this.applicantMonthlyIncome = applicantMonthlyIncome; }

    public int getApplicantCibilScore() { return applicantCibilScore; }
    public void setApplicantCibilScore(int applicantCibilScore) { this.applicantCibilScore = applicantCibilScore; }

    public String getLoanPurpose() { return loanPurpose; }
    public void setLoanPurpose(String loanPurpose) { this.loanPurpose = loanPurpose; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getAdminRemarks() { return adminRemarks; }
    public void setAdminRemarks(String adminRemarks) { this.adminRemarks = adminRemarks; }

    public LocalDateTime getAppliedAt() { return appliedAt; }
    public void setAppliedAt(LocalDateTime appliedAt) { this.appliedAt = appliedAt; }

    public LocalDateTime getDecisionAt() { return decisionAt; }
    public void setDecisionAt(LocalDateTime decisionAt) { this.decisionAt = decisionAt; }
}
