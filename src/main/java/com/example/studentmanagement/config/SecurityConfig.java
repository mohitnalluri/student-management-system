package com.example.studentmanagement.config;

import com.example.studentmanagement.service.UserService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.builders.WebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    private final UserService userService;

    public SecurityConfig(UserService userService) {
        this.userService = userService;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        System.out.println("Working");
        http
                .authorizeHttpRequests(authorizeRequests ->
                        authorizeRequests
                                // Allow static resources without authentication
                                .requestMatchers("/css/**", "/js/**", "/images/**").permitAll()
                                // Allow specific pages
                                .requestMatchers("/admin/**").hasRole("ADMIN")
                                .requestMatchers("/teacher/**").hasRole("TEACHER")
                                .requestMatchers("/students/**", "/attendance/**").permitAll()
                                //.hasAnyRole("STUDENT", "TEACHER")
                                .requestMatchers("/test").permitAll()
                                .requestMatchers("/login").permitAll()
                                .requestMatchers("/students").permitAll()
                                .anyRequest().authenticated()
                )
                .formLogin(formLogin ->
                        formLogin
                                .loginPage("/login")
                                .defaultSuccessUrl("/students/all",true)
                                //.failureUrl("/login?error=true")
                                .permitAll()
                )
                .logout(logout ->
                        logout.permitAll()
                );
        return http.build();
    }

   /* @Bean
    public BCryptPasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
*/
}
