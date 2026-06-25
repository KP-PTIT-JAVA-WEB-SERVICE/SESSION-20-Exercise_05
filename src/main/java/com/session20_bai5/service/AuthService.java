package com.session20_bai5.service;

import com.session20_bai5.dto.AuthResponse;
import com.session20_bai5.dto.LoginRequest;
import com.session20_bai5.dto.RefreshTokenRequest;
import com.session20_bai5.entity.AuthSession;
import com.session20_bai5.entity.FanAccount;
import com.session20_bai5.repository.AuthSessionRepository;
import com.session20_bai5.repository.FanAccountRepository;
import com.session20_bai5.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final FanAccountRepository fanAccountRepository;
    private final AuthSessionRepository authSessionRepository;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );

        FanAccount fan = fanAccountRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Fan not found"));

        UserDetails userDetails = new User(
                fan.getEmail(),
                fan.getPassword(),
                Stream.of(fan.getRole())
                        .map(role -> new SimpleGrantedAuthority("ROLE_" + role))
                        .toList()
        );

        String accessToken = jwtService.generateAccessToken(userDetails);
        String refreshToken = jwtService.generateRefreshToken(userDetails);

        AuthSession authSession = AuthSession.builder()
                .refreshTokenValue(refreshToken)
                .isRevoked(false)
                .isExpired(false)
                .fan(fan)
                .build();
        authSessionRepository.save(authSession);

        return AuthResponse.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .build();
    }

    public AuthResponse refresh(RefreshTokenRequest request) {
        AuthSession authSession = authSessionRepository.findByRefreshTokenValue(request.getRefreshToken())
                .orElseThrow(() -> new RuntimeException("Refresh token not found"));

        if (authSession.isRevoked() || authSession.isExpired()) {
            throw new RuntimeException("Refresh token is revoked or expired");
        }

        String email = jwtService.extractEmail(request.getRefreshToken());
        FanAccount fan = fanAccountRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Fan not found"));

        UserDetails userDetails = new User(
                fan.getEmail(),
                fan.getPassword(),
                Stream.of(fan.getRole())
                        .map(role -> new SimpleGrantedAuthority("ROLE_" + role))
                        .toList()
        );

        if (!jwtService.isTokenValid(request.getRefreshToken(), userDetails)) {
            throw new RuntimeException("Refresh token is invalid");
        }

        String newAccessToken = jwtService.generateAccessToken(userDetails);

        return AuthResponse.builder()
                .accessToken(newAccessToken)
                .refreshToken(request.getRefreshToken())
                .build();
    }

    public void logout(String email) {
        FanAccount fan = fanAccountRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Fan not found"));

        authSessionRepository.findAllByFanIdAndIsRevokedFalse(fan.getId())
                .stream()
                .peek(session -> {
                    session.setRevoked(true);
                    session.setExpired(true);
                })
                .forEach(authSessionRepository::save);

        SecurityContextHolder.clearContext();
    }
}
