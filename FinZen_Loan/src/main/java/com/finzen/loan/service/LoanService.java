package com.finzen.loan.service;

import com.finzen.loan.model.*;
import com.finzen.loan.repo.*;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.*;

@Service
public class LoanService {

    private final UserAccountRepo userRepo;
    private final LoanSchemeRepo schemeRepo;
    private final LoanApplicationRepo applicationRepo;
    private final EmiInstallmentRepo installmentRepo;
    private final EmiCalculatorService emiCalculator;

    public LoanService(UserAccountRepo userRepo,
                       LoanSchemeRepo schemeRepo,
                       LoanApplicationRepo applicationRepo,
                       EmiInstallmentRepo installmentRepo,
                       EmiCalculatorService emiCalculator) {
        this.userRepo = userRepo;
        this.schemeRepo = schemeRepo;
        this.applicationRepo = applicationRepo;
        this.installmentRepo = installmentRepo;
        this.emiCalculator = emiCalculator;
    }

    @PostConstruct
    public void seedInitialData() {
        if (userRepo.findByEmail("admin@finzen.in").isEmpty()) {
            UserAccount admin = new UserAccount();
            admin.setFullName("FinZen Credit Officer");
            admin.setEmail("admin@finzen.in");
            admin.setPhone("9876543210");
            admin.setPanNumber("ABCDE1234F");
            admin.setPassword("admin123");
            admin.setRole("ADMIN");
            admin.setMonthlyIncome(120000);
            admin.setCibilScore(820);
            userRepo.save(admin);
        }

        if (userRepo.findByEmail("rahul@finzen.in").isEmpty()) {
            UserAccount demoUser = new UserAccount();
            demoUser.setFullName("Rahul Deshmukh");
            demoUser.setEmail("rahul@finzen.in");
            demoUser.setPhone("9822011223");
            demoUser.setPanNumber("FGHIJ5678K");
            demoUser.setPassword("user123");
            demoUser.setRole("CUSTOMER");
            demoUser.setMonthlyIncome(65000);
            demoUser.setCibilScore(785);
            demoUser.setInstaEmiCardActive(true);
            demoUser.setEmiCardLimit(200000);
            userRepo.save(demoUser);
        }

        seedScheme("FZ-PL-01", "Insta Personal Loan", "PERSONAL", 25000, 2500000, 11.25, 6, 60, 1.5, 720, "Instant Approval", "Collateral-free personal loan with quick digital sanction and flexible tenure up to 60 months.");
        seedScheme("FZ-HL-02", "Prime Home Finance", "HOME", 500000, 10000000, 8.50, 12, 240, 0.75, 740, "Low ROI 8.50%", "Dream home financing with balance transfer facility and long-term repayment comfort.");
        seedScheme("FZ-BL-03", "MSME Growth Business Loan", "BUSINESS", 100000, 5000000, 13.50, 12, 84, 2.0, 710, "Working Capital", "Fast-track capital for retail expansion, inventory restocking, and commercial upgrades.");
        seedScheme("FZ-VL-04", "Auto & Two-Wheeler Loan", "VEHICLE", 50000, 2000000, 9.75, 12, 72, 1.25, 700, "Up to 95% Funding", "Easy vehicle loans for two-wheelers, electric scooters, and family cars.");
        seedScheme("FZ-EC-05", "FinZen Insta EMI Card", "EMI_CARD", 15000, 300000, 0.0, 3, 18, 0.0, 680, "No-Cost EMI Ready", "Pre-qualified digital credit line for electronics, appliances, healthcare, and lifestyle shopping.");
        seedScheme("FZ-EL-06", "Higher Education Loan", "EDUCATION", 100000, 3500000, 9.25, 12, 120, 1.0, 700, "Moratorium Ready", "Covers tuition, hostel, exam, and overseas study expenses with flexible repayment options.");
        seedScheme("FZ-GL-07", "Instant Gold Loan", "GOLD", 25000, 3000000, 9.00, 3, 36, 0.5, 650, "Same-Day Disbursal", "Low-interest liquidity against household gold ornaments with minimal documentation.");
        seedScheme("FZ-ML-08", "Health & Medical Emergency Loan", "MEDICAL", 20000, 1500000, 10.75, 6, 48, 1.0, 680, "Rapid Sanction", "Quick financial support for hospitalization, surgeries, dental care, and diagnostics.");
        seedScheme("FZ-LAP-09", "Loan Against Property (LAP)", "PROPERTY", 500000, 15000000, 9.50, 12, 180, 1.0, 730, "High Value Credit", "Unlock property value at competitive interest rates for business expansion or major milestones.");
    }

    private void seedScheme(String code, String name, String category, double minAmt, double maxAmt,
                              double roi, int minTenure, int maxTenure, double feePct, int minCibil,
                              String badge, String desc) {
        if (schemeRepo.findBySchemeCode(code).isEmpty()) {
            LoanScheme s = new LoanScheme();
            s.setSchemeCode(code);
            s.setName(name);
            s.setCategory(category);
            s.setMinAmount(minAmt);
            s.setMaxAmount(maxAmt);
            s.setAnnualInterestRate(roi);
            s.setMinTenureMonths(minTenure);
            s.setMaxTenureMonths(maxTenure);
            s.setProcessingFeePercent(feePct);
            s.setMinCibilRequired(minCibil);
            s.setHighlightBadge(badge);
            s.setDescription(desc);
            schemeRepo.save(s);
        }
    }

    public UserAccount authenticate(String email, String password) {
        return userRepo.findByEmailAndPassword(email.trim(), password).orElse(null);
    }

    public UserAccount registerCustomer(UserAccount user) throws Exception {
        if (userRepo.findByEmail(user.getEmail().trim()).isPresent()) {
            throw new Exception("An account with this email already exists.");
        }
        user.setEmail(user.getEmail().trim().toLowerCase());
        user.setPanNumber(user.getPanNumber().trim().toUpperCase());
        user.setRole("CUSTOMER");
        if (user.getCibilScore() < 300 || user.getCibilScore() > 900) {
            user.setCibilScore(750);
        }
        return userRepo.save(user);
    }

    public List<LoanScheme> getAllSchemes(String category) {
        if (category != null && !category.isBlank() && !"ALL".equalsIgnoreCase(category)) {
            return schemeRepo.findByCategoryIgnoreCase(category);
        }
        return schemeRepo.findAll();
    }

    public LoanScheme getSchemeById(Long id) {
        return schemeRepo.findById(id).orElse(null);
    }

    public Map<String, Object> evaluateEligibility(double monthlyIncome, int cibilScore, double requestedAmount) {
        // Max recommended EMI is 50% of net monthly income
        double maxAffordableEmi = monthlyIncome * 0.50;
        // Rough 12% 36m capacity estimate
        double estimatedMaxLoan = Math.max(25000, maxAffordableEmi * 30.0);
        boolean eligible = cibilScore >= 680 && monthlyIncome >= 15000;

        String riskBand;
        if (cibilScore >= 775) riskBand = "PRIME (Low Risk)";
        else if (cibilScore >= 700) riskBand = "STANDARD (Moderate Risk)";
        else riskBand = "REVIEW REQUIRED";

        Map<String, Object> result = new LinkedHashMap<>();
        result.put("eligible", eligible);
        result.put("riskBand", riskBand);
        result.put("maxAffordableEmi", emiCalculator.round2(maxAffordableEmi));
        result.put("estimatedMaxLoan", emiCalculator.round2(estimatedMaxLoan));
        result.put("withinCapacity", requestedAmount <= estimatedMaxLoan);
        return result;
    }

    @Transactional
    public LoanApplication submitLoanApplication(UserAccount applicant, Long schemeId, double amount,
                                                 int tenureMonths, String employmentType,
                                                 double monthlyIncome, int cibilScore, String purpose) throws Exception {
        LoanScheme scheme = schemeRepo.findById(schemeId)
                .orElseThrow(() -> new Exception("Selected loan scheme not found."));

        if (amount < scheme.getMinAmount() || amount > scheme.getMaxAmount()) {
            throw new Exception("Amount must be between ₹" + (long) scheme.getMinAmount() + " and ₹" + (long) scheme.getMaxAmount());
        }
        if (tenureMonths < scheme.getMinTenureMonths() || tenureMonths > scheme.getMaxTenureMonths()) {
            throw new Exception("Tenure must be between " + scheme.getMinTenureMonths() + " and " + scheme.getMaxTenureMonths() + " months.");
        }

        Map<String, Double> calc = emiCalculator.calculateEmiBreakdown(
                amount, scheme.getAnnualInterestRate(), tenureMonths, scheme.getProcessingFeePercent());

        LoanApplication app = new LoanApplication();
        app.setApplicationRef("LN-" + (100000 + new Random().nextInt(900000)));
        app.setApplicant(applicant);
        app.setScheme(scheme);
        app.setPrincipalAmount(emiCalculator.round2(amount));
        app.setAnnualInterestRate(scheme.getAnnualInterestRate());
        app.setTenureMonths(tenureMonths);
        app.setMonthlyEmi(calc.get("monthlyEmi"));
        app.setTotalInterest(calc.get("totalInterest"));
        app.setTotalPayable(calc.get("totalPayable"));
        app.setProcessingFee(calc.get("processingFee"));
        app.setDisbursalAmount(calc.get("disbursalAmount"));
        app.setEmploymentType(employmentType);
        app.setApplicantMonthlyIncome(monthlyIncome);
        app.setApplicantCibilScore(cibilScore);
        app.setLoanPurpose(purpose);

        // Automated credit rule check for instant pre-approval flag in remarks
        if (cibilScore >= scheme.getMinCibilRequired() && calc.get("monthlyEmi") <= monthlyIncome * 0.55) {
            app.setStatus("PENDING_REVIEW");
            app.setAdminRemarks("Auto-screened: Credit score & FOIR within norms. Awaiting final officer sign-off.");
        } else {
            app.setStatus("PENDING_REVIEW");
            app.setAdminRemarks("Auto-screened: Manual underwriting check recommended (CIBIL/FOIR threshold).");
        }

        return applicationRepo.save(app);
    }

    public List<LoanApplication> getApplicationsForUser(UserAccount user) {
        return applicationRepo.findByApplicantOrderByAppliedAtDesc(user);
    }

    public List<LoanApplication> getAllApplications() {
        return applicationRepo.findAllByOrderByAppliedAtDesc();
    }

    public LoanApplication getApplicationById(Long id) {
        return applicationRepo.findById(id).orElse(null);
    }

    @Transactional
    public void processLoanDecision(Long applicationId, String decision, String remarks) {
        LoanApplication app = applicationRepo.findById(applicationId).orElse(null);
        if (app == null) return;

        app.setDecisionAt(LocalDateTime.now());
        if ("APPROVE".equalsIgnoreCase(decision)) {
            app.setStatus("DISBURSED");
            app.setAdminRemarks(remarks != null && !remarks.isBlank() ? remarks : "Approved & Disbursed to linked bank account.");
            generateEmiSchedule(app);
        } else if ("REJECT".equalsIgnoreCase(decision)) {
            app.setStatus("REJECTED");
            app.setAdminRemarks(remarks != null && !remarks.isBlank() ? remarks : "Application declined per credit policy.");
        }
        applicationRepo.save(app);
    }

    private void generateEmiSchedule(LoanApplication app) {
        if (!installmentRepo.findByLoanApplicationOrderByInstallmentNumberAsc(app).isEmpty()) {
            return;
        }
        double balance = app.getPrincipalAmount();
        double monthlyRate = (app.getAnnualInterestRate() / 12.0) / 100.0;
        double emi = app.getMonthlyEmi();
        LocalDate dueDate = LocalDate.now().plusMonths(1);

        List<EmiInstallment> list = new ArrayList<>();
        for (int i = 1; i <= app.getTenureMonths(); i++) {
            double interestPart = (monthlyRate == 0) ? 0.0 : emiCalculator.round2(balance * monthlyRate);
            double principalPart = emiCalculator.round2(emi - interestPart);
            if (i == app.getTenureMonths() || principalPart > balance) {
                principalPart = emiCalculator.round2(balance);
            }
            balance = Math.max(0.0, emiCalculator.round2(balance - principalPart));

            EmiInstallment inst = new EmiInstallment();
            inst.setLoanApplication(app);
            inst.setInstallmentNumber(i);
            inst.setDueDate(dueDate.plusMonths(i - 1));
            inst.setEmiAmount(emiCalculator.round2(principalPart + interestPart));
            inst.setPrincipalComponent(principalPart);
            inst.setInterestComponent(interestPart);
            inst.setRemainingBalance(balance);
            inst.setPaymentStatus("DUE");
            list.add(inst);
        }
        installmentRepo.saveAll(list);
    }

    public List<EmiInstallment> getSchedule(Long applicationId) {
        LoanApplication app = getApplicationById(applicationId);
        if (app == null) return List.of();
        return installmentRepo.findByLoanApplicationOrderByInstallmentNumberAsc(app);
    }

    @Transactional
    public void payInstallment(Long installmentId) {
        installmentRepo.findById(installmentId).ifPresent(inst -> {
            if (!"PAID".equals(inst.getPaymentStatus())) {
                inst.setPaymentStatus("PAID");
                inst.setPaidDate(LocalDate.now());
                inst.setTransactionRef("TXN-" + (1000000 + new Random().nextInt(9000000)));
                installmentRepo.save(inst);

                LoanApplication loan = inst.getLoanApplication();
                List<EmiInstallment> all = installmentRepo.findByLoanApplicationOrderByInstallmentNumberAsc(loan);
                boolean allPaid = all.stream().allMatch(x -> "PAID".equals(x.getPaymentStatus()));
                if (allPaid) {
                    loan.setStatus("CLOSED");
                    applicationRepo.save(loan);
                }
            }
        });
    }

    public Map<String, Object> getDashboardMetrics() {
        List<LoanApplication> all = applicationRepo.findAll();
        double totalDisbursed = all.stream()
                .filter(a -> "DISBURSED".equals(a.getStatus()) || "CLOSED".equals(a.getStatus()))
                .mapToDouble(LoanApplication::getPrincipalAmount)
                .sum();
        Map<String, Object> metrics = new LinkedHashMap<>();
        metrics.put("totalApplications", all.size());
        metrics.put("pendingCount", applicationRepo.countByStatus("PENDING_REVIEW"));
        metrics.put("disbursedCount", applicationRepo.countByStatus("DISBURSED"));
        metrics.put("totalDisbursedAmount", emiCalculator.round2(totalDisbursed));
        return metrics;
    }
    public List<UserAccount> getAllUsers() {
        return userRepo.findAllByOrderByIdAsc();
    }

    public UserAccount getUserById(Long id) {
        return userRepo.findById(id).orElse(null);
    }

    @Transactional
    public void updateUserByAdmin(Long userId,
                                  String fullName,
                                  String email,
                                  String phone,
                                  String panNumber,
                                  String role,
                                  double monthlyIncome,
                                  int cibilScore,
                                  boolean instaEmiCardActive,
                                  double emiCardLimit) throws Exception {
        UserAccount user = userRepo.findById(userId)
                .orElseThrow(() -> new Exception("User account not found."));

        String normalizedEmail = email.trim().toLowerCase();
        userRepo.findByEmail(normalizedEmail).ifPresent(existing -> {
            if (!existing.getId().equals(userId)) {
                throw new RuntimeException("Email is already used by another account.");
            }
        });

        user.setFullName(fullName.trim());
        user.setEmail(normalizedEmail);
        user.setPhone(phone.trim());
        user.setPanNumber(panNumber.trim().toUpperCase());
        user.setRole("ADMIN".equalsIgnoreCase(role) ? "ADMIN" : "CUSTOMER");
        user.setMonthlyIncome(emiCalculator.round2(monthlyIncome));
        user.setCibilScore(Math.max(300, Math.min(900, cibilScore)));
        user.setInstaEmiCardActive(instaEmiCardActive);
        user.setEmiCardLimit(emiCalculator.round2(emiCardLimit));

        userRepo.save(user);
    }
    
}
