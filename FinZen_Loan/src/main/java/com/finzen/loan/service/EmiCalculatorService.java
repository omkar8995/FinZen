package com.finzen.loan.service;

import org.springframework.stereotype.Service;
import java.util.LinkedHashMap;
import java.util.Map;

@Service
public class EmiCalculatorService {

    /**
     * Standard reducing balance EMI formula:
     * EMI = [P * r * (1 + r)^n] / [(1 + r)^n - 1]
     */
    public Map<String, Double> calculateEmiBreakdown(double principal, double annualRate, int tenureMonths, double processingFeePct) {
        double monthlyRate = (annualRate / 12.0) / 100.0;
        double emi;
        if (monthlyRate == 0) {
            emi = principal / tenureMonths;
        } else {
            double factor = Math.pow(1 + monthlyRate, tenureMonths);
            emi = (principal * monthlyRate * factor) / (factor - 1);
        }

        double totalPayable = emi * tenureMonths;
        double totalInterest = Math.max(0, totalPayable - principal);
        double processingFee = (principal * processingFeePct) / 100.0;
        double disbursalAmount = Math.max(0, principal - processingFee);

        Map<String, Double> breakdown = new LinkedHashMap<>();
        breakdown.put("monthlyEmi", round2(emi));
        breakdown.put("totalInterest", round2(totalInterest));
        breakdown.put("totalPayable", round2(totalPayable));
        breakdown.put("processingFee", round2(processingFee));
        breakdown.put("disbursalAmount", round2(disbursalAmount));
        return breakdown;
    }

    public double round2(double value) {
        return Math.round(value * 100.0) / 100.0;
    }
}
