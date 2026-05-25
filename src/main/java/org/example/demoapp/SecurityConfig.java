package org.example.demoapp;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        return http
                .csrf(csrf -> csrf.disable()) // for easy Postman testing
                .authorizeHttpRequests(auth -> auth
                        .requestMatchers("/shop").permitAll()
                        .requestMatchers("/orders").hasAuthority("EMPLOYEE")
                        .requestMatchers("/payments").hasAuthority("FINANCE")
                        .anyRequest().authenticated()
                )
                .httpBasic(Customizer.withDefaults())
                .build();
    }

    @Bean
    UserDetailsService users(PasswordEncoder encoder) {
        UserDetails bob = User.withUsername("Bob")
                .password(encoder.encode("bob123"))
                .authorities("EMPLOYEE", "SALES")
                .build();

        UserDetails mary = User.withUsername("Mary")
                .password(encoder.encode("mary123"))
                .authorities("EMPLOYEE", "FINANCE")
                .build();

        return new InMemoryUserDetailsManager(bob, mary);
    }

    @Bean
    PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}

