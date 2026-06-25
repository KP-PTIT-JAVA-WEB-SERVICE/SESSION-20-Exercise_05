package com.session20_bai5.repository;

import com.session20_bai5.entity.AuthSession;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AuthSessionRepository extends JpaRepository<AuthSession, Long> {
    Optional<AuthSession> findByRefreshTokenValue(String refreshTokenValue);
    List<AuthSession> findAllByFanIdAndIsRevokedFalse(Long fanId);
    List<AuthSession> findAllByFanId(Long fanId);
}
