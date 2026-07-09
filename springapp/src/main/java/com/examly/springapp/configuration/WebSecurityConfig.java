package com.examly.springapp.configuration;

import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.context.annotation.Bean;

@Configuration
public class WebSecurityConfig {

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
            .csrf().disable()
            .authorizeRequests()
            .antMatchers(
                "/api/**",
                "/h2-console/**",
                "/swagger-ui.html",
                "/swagger-ui/**",
                "/v2/api-docs",
                "/v3/api-docs/**",
                "/swagger-resources/**",
                "/webjars/**",
                "/configuration/**"
            ).permitAll()
            .anyRequest().permitAll()
            .and()
            .headers()
            .frameOptions().disable();

        return http.build();
    }
}