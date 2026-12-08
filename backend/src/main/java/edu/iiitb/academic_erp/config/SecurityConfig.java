
package edu.iiitb.academic_erp.config;

import edu.iiitb.academic_erp.security.PortalOAuth2UserService;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    SecurityFilterChain securityFilterChain(
            HttpSecurity http,
            PortalOAuth2UserService oauth
    ) throws Exception {

        http
            .authorizeHttpRequests(auth -> auth

                .requestMatchers(
                        "/",
                        "/login",
                        "/css/**",
                        "/error",
                        "/favicon.ico",
                        "/.well-known/**"
                ).permitAll()

                .requestMatchers(
                        "/employee/**",
                        "/salary/**"
                ).hasRole("USER")

                .requestMatchers(
                        "/admin/**"
                ).hasRole("ADMIN")

                .anyRequest().authenticated()
            )

            .oauth2Login(oauth2 -> oauth2

                .loginPage("/login")

                .userInfoEndpoint(userInfo ->
                        userInfo.oidcUserService(oauth)
                )

                .defaultSuccessUrl("/home", true)
            )

            .logout(logout -> logout

                .logoutSuccessUrl("/login?logout")

                .invalidateHttpSession(true)

                .clearAuthentication(true)
            );

        return http.build();
    }
}
