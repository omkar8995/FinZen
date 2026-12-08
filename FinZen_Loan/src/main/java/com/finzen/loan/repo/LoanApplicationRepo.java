package com.finzen.loan.repo;

import com.finzen.loan.model.LoanApplication;
import com.finzen.loan.model.UserAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface LoanApplicationRepo extends JpaRepository<LoanApplication, Long> {
    List<LoanApplication> findByApplicantOrderByAppliedAtDesc(UserAccount applicant);
    List<LoanApplication> findAllByOrderByAppliedAtDesc();
    long countByStatus(String status);
}
