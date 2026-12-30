package com.training.demo.config;



import org.springframework.security.config.Customizer;
import org.springframework.security.core.userdetails.User;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.http.HttpMethod;
@Configuration
@EnableWebSecurity
public class SecurityConfig {
	 	@Bean
	    public SecurityFilterChain securityFilterChain(
	            HttpSecurity http) throws Exception {

	        http
	            .csrf(csrf -> csrf.disable())

	            .authorizeHttpRequests(auth -> auth

	                // Allow Swagger documentation
	                .requestMatchers(
	                    "/swagger-ui/**",
	                    "/swagger-ui.html",
	                    "/v3/api-docs/**"
	                ).permitAll()

	                // Allow customer registration
	                .requestMatchers(
	                    "/api/customers/register"
	                ).permitAll()

	                // Protect remaining APIs
//	                .anyRequest().authenticated()
	             // Allow Swagger documentation
	                .requestMatchers(
	                    "/swagger-ui/**",
	                    "/swagger-ui.html",
	                    "/v3/api-docs/**"
	                ).permitAll()

	                // Allow customer registration
	                .requestMatchers(
	                    "/api/customers/register"
	                ).permitAll()

	                // Only ADMIN can delete customers
	                .requestMatchers(
	                    HttpMethod.DELETE,
	                    "/api/customers/**"
	                ).hasRole("ADMIN")

	                // Protect all remaining APIs
	                .anyRequest().authenticated()
	            )

	            .httpBasic(Customizer.withDefaults());

	        return http.build();
	    }

	    @Bean
	    public UserDetailsService userDetailsService(
	            PasswordEncoder passwordEncoder) {

	        UserDetails admin = User.builder()
	            .username("admin")
	            .password(passwordEncoder.encode("admin123"))
	            .roles("ADMIN")
	            .build();

	        UserDetails customer = User.builder()
	            .username("customer")
	            .password(passwordEncoder.encode("customer123"))
	            .roles("CUSTOMER")
	            .build();

	        return new InMemoryUserDetailsManager(admin, customer);
	    }

	    @Bean
	    public PasswordEncoder passwordEncoder() {
	        return new BCryptPasswordEncoder();
	    }

}
