package com.velocity.insurance.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

import com.velocity.insurance.service.CustomerService;

@Configuration
@EnableWebSecurity
public class CustomerConfig {
	@Autowired
	private CustomerService customerService;
	
	@Bean
	//used to encrypt original password
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}	
	//used to load user data from customerservice
	@Bean
	public AuthenticationProvider authProvider() {
		DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider(customerService);
		authProvider.setPasswordEncoder(passwordEncoder());
		return authProvider;
	}
	//used to manage authentication
	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration config)throws Exception {
		return config.getAuthenticationManager();
	}
	//securityFilterChain - used to write custom security
	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity httpSecurity)throws Exception {
		return httpSecurity.
				csrf(csrf-> csrf.disable())
				.authorizeHttpRequests(auth -> auth
						.requestMatchers("/Register","/Login","/Unlock")
						.permitAll()
						.anyRequest()
						.authenticated()).build();
	}

}
