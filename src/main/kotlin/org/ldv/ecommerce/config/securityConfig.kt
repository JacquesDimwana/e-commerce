package org.ldv.ecommerce.config

import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.security.authentication.AuthenticationManager
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity
import org.springframework.security.config.annotation.web.builders.HttpSecurity
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.security.web.SecurityFilterChain

@Configuration
@EnableMethodSecurity
class SecurityConfig {

    // --------------------------------------------------------
    //  ENCODAGE DU MOT DE PASSE
    // --------------------------------------------------------
    @Bean
    fun passwordEncoder(): PasswordEncoder = BCryptPasswordEncoder()


    // --------------------------------------------------------
    //  CONFIGURATION PRINCIPALE DE SPRING SECURITY
    // --------------------------------------------------------
    @Bean
    fun filterChain(http: HttpSecurity): SecurityFilterChain {

        http
            // -------------------------------------------------
            //  CSRF ACTIVÉ (OBLIGATOIRE POUR LES FORMULAIRES)
            // -------------------------------------------------
            // CSRF activé automatiquement (aucune configuration nécessaire)

            // -------------------------------------------------
            //  GESTION DES AUTORISATIONS
            // -------------------------------------------------
            .authorizeHttpRequests { auth ->

                // Pages accessibles sans être connecté
                auth
                    .requestMatchers(
                        "/",
                        "/login",
                        "/inscription",
                        "/produits",
                        "/contact",
                        "/a-propos",
                        "/rgpd",
                        "/css/**",
                        "/js/**",
                        "/img/**"
                    ).permitAll()

                    // Zone admin
                    .requestMatchers("/admin/**").hasRole("ADMIN")

                    // Zone client
                    .requestMatchers("/client/**").hasRole("CLIENT")

                    // Toute autre requête nécessite une authentification
                    .anyRequest().authenticated()
            }


            // -------------------------------------------------
            //  FORMULAIRE DE LOGIN PERSONNALISÉ
            // -------------------------------------------------
            .formLogin { form ->
                form
                    .loginPage("/login")
                    .defaultSuccessUrl("/profil")   // après login, redirection selon rôle
                    .failureUrl("/login?error=true")
                    .permitAll()
            }


            // -------------------------------------------------
            //  LOGOUT
            // -------------------------------------------------
            .logout { logout ->
                logout
                    .logoutUrl("/logout")
                    .logoutSuccessUrl("/")
                    .permitAll()
            }

        return http.build()
    }


    // --------------------------------------------------------
    //  AUTHENTICATION MANAGER
    // --------------------------------------------------------
    @Bean
    fun authenticationManager(config: AuthenticationConfiguration): AuthenticationManager {
        return config.authenticationManager
    }
}
