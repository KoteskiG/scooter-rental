package com.scooter.main_app;

import java.util.Locale;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AccountService implements UserDetailsService {
    private final AccountRepository accounts;
    private final PasswordEncoder encoder;

    public AccountService(AccountRepository accounts, PasswordEncoder encoder) {
        this.accounts = accounts;
        this.encoder = encoder;
    }

    public boolean register(SignupForm form) {
        if (accounts.existsByEmail(form.getEmail())) return false;
        try {
            accounts.save(new Account(form, encoder.encode(form.getPassword())));
            return true;
        } catch (DataIntegrityViolationException e) {
            return false;
        }
    }

    @Override
    public UserDetails loadUserByUsername(String email) {
        return accounts.findByEmail(email.trim().toLowerCase(Locale.ROOT))
                .map(a -> User.withUsername(a.getEmail()).password(a.getPasswordHash()).roles("USER").build())
                .orElseThrow(() -> new UsernameNotFoundException("Unknown account"));
    }
}
