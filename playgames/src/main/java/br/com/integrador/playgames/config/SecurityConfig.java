
package br.com.integrador.playgames.config;

import br.com.integrador.playgames.Model.Usuario;

import br.com.integrador.playgames.Repository.UsuarioRepository;

import org.springframework.http.HttpMethod;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;

@Configuration
public class SecurityConfig {

    @Bean//proteção da senha
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean//Buscar usuario no banco
    public UserDetailsService userDetailsService(
            UsuarioRepository repository) {

        return email -> {

            var usuario = repository.findByEmail(email)
                .orElseThrow(() ->
                    new UsernameNotFoundException(
                        "Usuário não encontrado"
                    )
                );

            return User.withUsername(usuario.getEmail())
                .password(usuario.getSenha())
                .roles(usuario.getTipo().name())
                .build();
        };
    }

    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http) throws Exception {

        http
            .authorizeHttpRequests(auth -> auth

                //Páginas públicas
                .requestMatchers("/", "/login", "/cadastrar", "/css/**", "/js/**")
                    .permitAll()

                //Cadastro público de clientes    
                .requestMatchers(HttpMethod.POST,"/api/usuarios")
                    .permitAll()    

                //Página de clientes    
                .requestMatchers("/cliente/**")
                    .hasRole("CLIENTE")

                //Página de funcionários    
                .requestMatchers("/funcionario/**")
                    .hasRole("FUNCIONARIO")

                .anyRequest().authenticated()
            )

            .formLogin(form -> form
                .loginPage("/login")
                .usernameParameter("email")
                .failureUrl("/login?error")
                .successHandler((request, response, authentication) -> {

                    boolean funcionario = authentication
                        .getAuthorities()
                        .stream()
                        .anyMatch(a ->
                            a.getAuthority().equals("ROLE_FUNCIONARIO")
                        );

                    if (funcionario) {
                        response.sendRedirect("/funcionario/home");
                    } else {
                        response.sendRedirect("/cliente/home");
                    }
                })

                .permitAll()
            )

            .logout(logout -> logout
                .logoutSuccessUrl("/login?logout")
                .permitAll()
            );

        return http.build();
    }
 
}
