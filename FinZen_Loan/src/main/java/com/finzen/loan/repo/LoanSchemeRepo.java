package com.finzen.loan.repo;

import com.finzen.loan.model.LoanScheme;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface LoanSchemeRepo extends JpaRepository<LoanScheme, Long> {
    Optional<LoanScheme> findBySchemeCode(String schemeCode);
    List<LoanScheme> findByCategoryIgnoreCase(String category);
}
