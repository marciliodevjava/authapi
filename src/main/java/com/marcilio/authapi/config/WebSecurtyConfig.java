package com.marcilio.authapi.config;

import com.marcilio.authapi.config.filter.AuthFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.util.matcher.AndRequestMatcher;
import org.springframework.security.web.util.matcher.AntPathRequestMatcher;

@Configuration
@EnableWebSecurity
public class WebSecurtyConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity) throws Exception {
        httpSecurity.csrf((crsf) -> {
                    crsf.disable();
                })
                .authorizeHttpRequests((auth) -> {
                    auth.requestMatchers(new AntPathRequestMatcher("/open", "GET")).permitAll()
                            .requestMatchers(new AntPathRequestMatcher("/users", "POST")).permitAll()
                            .requestMatchers(new AntPathRequestMatcher("/login", "POST")).permitAll()
                            .anyRequest().authenticated();
                }).addFilterBefore(new AuthFilter(), UsernamePasswordAuthenticationFilter.class);
        return httpSecurity.build();
    }
}
