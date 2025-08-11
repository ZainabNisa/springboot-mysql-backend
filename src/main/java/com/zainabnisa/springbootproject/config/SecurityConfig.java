package com.zainabnisa.springbootproject.config;

import java.util.List;
import static org.springframework.security.config.Customizer.withDefaults;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.ProviderManager;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import com.zainabnisa.springbootproject.security.JwtFilter;
import com.zainabnisa.springbootproject.services.CustomUserDetailsService;

@Configuration
@EnableWebSecurity



public class SecurityConfig {
	@Autowired
	private JwtFilter jwtFilter;
	
	@Bean
	public SecurityFilterChain securityfilterchain(HttpSecurity http) throws Exception
	{
		http
		.cors(withDefaults())
		.authorizeHttpRequests(auth->
		auth .requestMatchers(HttpMethod.POST, "/auth/login").permitAll() // ✅ Allow login
        .requestMatchers(HttpMethod.POST, "/api/users").permitAll()  // For registration
        .requestMatchers("/api/users/**").authenticated()
        .anyRequest().permitAll()
		)
      //.formLogin(form->form.permitAll().defaultSuccessUrl("/dashboard"))
      .csrf(csrf->csrf.disable())
      .sessionManagement(sess->sess.sessionCreationPolicy(SessionCreationPolicy.STATELESS)) 
      .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class);
		
		
		
		return http.build();
	}
	
	@Bean
	public UserDetailsService   userDetailsService()
	{
//		UserDetails user= User.withUsername("Zainab")
//				.password(PasswordEncoder.encode("123"))
//				.roles("user")
//				.build();
//		
//		UserDetails admin= User.withUsername("Fathima")
//				.password(PasswordEncoder.encode("123"))
//				.roles("admin")
//				.build();		
		return new CustomUserDetailsService();
		
		
	}
	
	
	@Bean
	public DaoAuthenticationProvider  authenticationProvider()
	{
		
		DaoAuthenticationProvider auth = new DaoAuthenticationProvider();
		auth.setUserDetailsService(userDetailsService());
		auth.setPasswordEncoder(passwordEncoder());
		return auth;
	}
	
	
	
	
	@Bean
	public PasswordEncoder passwordEncoder()
	{
		return new BCryptPasswordEncoder();
	}
	
	@Bean
	public AuthenticationManager authenticationManager()
	{
		return new ProviderManager(List.of(authenticationProvider()));
	}
	
	@Bean
	public CorsConfigurationSource corsConfigurationSource() {
	    CorsConfiguration config = new CorsConfiguration();
	    config.setAllowedOrigins(List.of("http://localhost:5500", "http://127.0.0.1:5500")); // both variants
	    config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
	    config.setAllowedHeaders(List.of("*"));
	    config.setAllowCredentials(true);

	    UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
	    source.registerCorsConfiguration("/**", config);
	    return source;
	}

	}
	
	
	
	
	

