package com.example.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;

@Configuration
public class AppConfig {

    @Bean
    UserDetailsService userDetailsService() {
		UserDetails user =  User.builder()
				.username("dj")
				.password(passwordEncoder().encode("abc"))
				.roles("ADMIN")
				.build();
		UserDetails user2 =  User.builder()
				.username("moon")
				.password(passwordEncoder().encode("moon"))
				.roles("ADMIN")
				.build();
		
		return new InMemoryUserDetailsManager(user, user2); // For InMemory Authentication
	}
	
	@Bean
	PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}
}
