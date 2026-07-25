package raihan.order.order.Security;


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
                       // USER & ADMIN boleh membuat order
.requestMatchers(
        HttpMethod.POST,
        "/api/order"
)
.hasAnyRole(
        "USER",
        "ADMIN"
)

// USER & ADMIN boleh melihat detail order
.requestMatchers(
        HttpMethod.GET,
        "/api/order/*"
)
.hasAnyRole(
        "USER",
        "ADMIN"
)

// USER & ADMIN boleh melihat detail order + produk
.requestMatchers(
        HttpMethod.GET,
        "/api/order/produk/*"
)
.hasAnyRole(
        "USER",
        "ADMIN"
)

// Hanya ADMIN boleh melihat semua order
.requestMatchers(
        HttpMethod.GET,
        "/api/order"
)
.hasRole("ADMIN")

// Hanya ADMIN boleh menghapus order
.requestMatchers(
        HttpMethod.DELETE,
        "/api/order/**"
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


