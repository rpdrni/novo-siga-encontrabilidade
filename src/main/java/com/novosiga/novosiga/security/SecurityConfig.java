package com.novosiga.novosiga.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
//                // DESABILITA CSRF (ÚTIL PARA TESTES E AULAS)
//                // Em produção, o ideal é NÃO desabilitar
//                .csrf(csrf -> csrf.disable())

                .authorizeHttpRequests(auth -> auth
                        .requestMatchers(
                                "/login", "/novosiga", "/css/**", "/images/**",
                                "/usuarios/criar", "/usuarios/salvar")
                        .permitAll()
                        // qualquer usuário logado
                        .requestMatchers("/home", "/produtos/foto/**", "/loja/**",
                                "/carrinho/**", "/meus-pedidos/**")
                        .authenticated()
                        // somente adm
                        .requestMatchers("/alunos/**", "/cursos/**", "/professores/**",
                                "/disciplinas/**", "/relatorios/**", "/produtos/**", "/pedidos/**")
                        .hasRole("ADMIN")
                        .anyRequest().authenticated())
                .formLogin(form -> form
                        .loginPage("/login")
                        .defaultSuccessUrl("/home", true)
                        .permitAll())
                .logout(logout -> logout
                        .logoutUrl("/efetuar-logout")
                        .logoutSuccessUrl("/novosiga")
                        .permitAll());

        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config)
            throws Exception {
        return config.getAuthenticationManager();
    }

}