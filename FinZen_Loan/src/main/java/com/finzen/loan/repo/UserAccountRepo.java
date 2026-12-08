package com.finzen.loan.repo;

import com.finzen.loan.model.UserAccount;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserAccountRepo extends JpaRepository<UserAccount, Long> {
    Optional<UserAccount> findByEmail(String email);
    Optional<UserAccount> findByEmailAndPassword(String email, String password);
    List<UserAccount> findAllByOrderByIdAsc();
}