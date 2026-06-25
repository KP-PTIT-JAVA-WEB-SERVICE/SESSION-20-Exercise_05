package com.session20_bai5.security;

import com.session20_bai5.entity.FanAccount;
import com.session20_bai5.repository.FanAccountRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.stream.Stream;

@Service
@RequiredArgsConstructor
public class CustomUserDetailsService implements UserDetailsService {

    private final FanAccountRepository fanAccountRepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        FanAccount fan = fanAccountRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Fan not found with email: " + email));

        return new User(
                fan.getEmail(),
                fan.getPassword(),
                Stream.of(fan.getRole())
                        .map(role -> new SimpleGrantedAuthority("ROLE_" + role))
                        .toList()
        );
    }
}
