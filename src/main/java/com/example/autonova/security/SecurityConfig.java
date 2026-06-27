package com.example.autonova.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/", "/login", "/signup", "/css/**", "/js/**", "/images/**", "/customer/cars/**").permitAll()
                .requestMatchers("/admin/**").hasRole("MASTER_ADMIN")
                .requestMatchers("/brand/**").hasRole("BRAND")
                .requestMatchers("/dealership/**").hasRole("MANAGER")
                .requestMatchers("/customer/appointments/**", "/customer/dashboard/**").hasRole("CUSTOMER")
                .requestMatchers("/finance/**").hasRole("FINANCE_EXECUTIVE")
                .requestMatchers("/manager/**").hasRole("MANAGER")
                .requestMatchers("/cse/**").hasRole("CUSTOMER_SERVICE_EXECUTIVE")
                .requestMatchers("/profile/**").authenticated()
                .anyRequest().authenticated()
            )
            .formLogin(form -> form
                .loginPage("/login")
                .defaultSuccessUrl("/", true)
                .permitAll()
            )
            .logout(logout -> logout
                .logoutSuccessUrl("/login?logout")
                .permitAll()
            );

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
