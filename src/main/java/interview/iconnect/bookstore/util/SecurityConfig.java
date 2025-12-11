package interview.iconnect.bookstore.util;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;


@Configuration
@EnableWebSecurity
public class SecurityConfig {

    @Autowired
    private JwtAuthFilter jwtAuthFilter;

    @Autowired
    private AuthenticationProvider authenticationProvider;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
            .csrf(AbstractHttpConfigurer::disable) 
            .authorizeHttpRequests(req -> req
                // ==============================
                // 1. PUBLIC (Bebas Akses)
                // ==============================
                .requestMatchers("/api/auth/**").permitAll()  
                .requestMatchers("/v3/api-docs/**", "/swagger-ui/**").permitAll()

                // ==============================
                // 2. BOOK & CATEGORY (READ ONLY)
                // ==============================
                .requestMatchers(HttpMethod.POST, "/api/books/list", "/api/books/fetch").permitAll()
                .requestMatchers(HttpMethod.POST, "/api/categories/list", "/api/categories/fetch").permitAll()

                // ==============================
                // 3. ADMIN ONLY (Create/Update/Delete)
                // ==============================
                // Buku & Kategori (Edit)
                .requestMatchers(HttpMethod.POST, "/api/books/**").hasAuthority("ADMIN")
                .requestMatchers(HttpMethod.POST, "/api/categories/**").hasAuthority("ADMIN")
                
                // Manajemen User (Kecuali /me)
                .requestMatchers(HttpMethod.POST, "/api/users/list", "/api/users/fetch", "/api/users/delete/**", "/api/users/update/**").hasAuthority("ADMIN")
                
                // Order Items (Laporan)
                .requestMatchers(HttpMethod.POST, "/api/order-items/**").hasAuthority("ADMIN")

                // ==============================
                // 4. USER & ADMIN (Authenticated)
                // ==============================
                // User Profil Sendiri
                .requestMatchers(HttpMethod.POST, "/api/users/me").authenticated() 
                
                // Transaksi Order
                .requestMatchers(HttpMethod.POST, "/api/orders/**").authenticated() 

                // ==============================
                // 5. SISANYA TOLAK
                // ==============================
                .anyRequest().authenticated()
            )
            .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
            .authenticationProvider(authenticationProvider)
            .addFilterBefore(jwtAuthFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}