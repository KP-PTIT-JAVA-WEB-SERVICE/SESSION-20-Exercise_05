package com.session20_bai5.repository;

import com.session20_bai5.entity.FanAccount;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FanAccountRepository extends JpaRepository<FanAccount, Long> {
    Optional<FanAccount> findByEmail(String email);
}
