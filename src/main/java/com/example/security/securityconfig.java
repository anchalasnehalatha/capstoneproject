package com.example.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class securityconfig {
@Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
            .formLogin(form -> form
                .loginPage("/req/login")        // matches ContentController
                .loginProcessingUrl("/login")   // form POST action
                .defaultSuccessUrl("/index")    // after success go to index
                .permitAll()
            )
            .authorizeHttpRequests(auth -> auth
                .requestMatchers("/req/signup").permitAll() // signup accessible
                .requestMatchers("/req/login").permitAll()  // login page accessible
                .anyRequest().authenticated()               // all others need login
            )
            .build();
    }
}
