package raihan.produk.produk.security;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
public class SecurityConfig {

    @Autowired
    private JwtAuthenticationFilter jwtFilter;

    @Bean
    public SecurityFilterChain filterChain(
            HttpSecurity http)
            throws Exception {

        http
                .csrf(csrf -> csrf.disable())

                .authorizeHttpRequests(auth -> auth

                        .requestMatchers(
                                "/h2-console/**"
                        ).permitAll()

                        .requestMatchers(
        "/actuator/**"
)
.permitAll()

                        .requestMatchers(
        HttpMethod.GET,
        "/api/produk/**"
)
.hasAnyRole(
        "USER",
        "ADMIN"
)

.requestMatchers(
        HttpMethod.POST,
        "/api/produk/**"
)
.hasRole("ADMIN")

.requestMatchers(
        HttpMethod.PUT,
        "/api/produk/**"
)
.hasRole("ADMIN")

.requestMatchers(
        HttpMethod.DELETE,
        "/api/produk/**"
)
.hasRole("ADMIN")

                        .anyRequest()
                        .authenticated()
                )

                .headers(headers ->
                        headers.frameOptions(
                                frame -> frame.disable()
                        )
                )

                .addFilterBefore(
                        jwtFilter,
                        UsernamePasswordAuthenticationFilter.class
                );

        return http.build();
    }
}

