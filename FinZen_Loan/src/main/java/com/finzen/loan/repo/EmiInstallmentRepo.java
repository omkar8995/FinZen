package com.finzen.loan.repo;

import com.finzen.loan.model.EmiInstallment;
import com.finzen.loan.model.LoanApplication;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface EmiInstallmentRepo extends JpaRepository<EmiInstallment, Long> {
    List<EmiInstallment> findByLoanApplicationOrderByInstallmentNumberAsc(LoanApplication loanApplication);
}
