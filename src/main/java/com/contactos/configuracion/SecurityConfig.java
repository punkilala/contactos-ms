package com.contactos.configuracion;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@EnableWebSecurity
@Configuration
public class SecurityConfig {
	@Bean
	public InMemoryUserDetailsManager userDetails () throws Exception{
		List<UserDetails> users = List.of(
				User.withUsername("user1").password("$2a$12$yOm6sbisTveEf8uih8qrReCBZWxmtrkgnbieRpiVL5eEfpEd9zbv.").authorities("USERS").build(),
				User.withUsername("user2").password("$2a$12$yOm6sbisTveEf8uih8qrReCBZWxmtrkgnbieRpiVL5eEfpEd9zbv.").authorities("OPERATOR").build(),
				User.withUsername("admin").password("$2a$12$yOm6sbisTveEf8uih8qrReCBZWxmtrkgnbieRpiVL5eEfpEd9zbv.").authorities("USERS, ADMIN").build()
			);
		return new InMemoryUserDetailsManager(users);
		
	}
	
	@Bean
	public SecurityFilterChain filterChain (HttpSecurity http) throws Exception {
		http.csrf(cur->cur.disable())
			.authorizeHttpRequests(auth->
				auth.requestMatchers(HttpMethod.GET, "/contactos").hasAuthority("USERS")
					.requestMatchers(HttpMethod.POST, "/contacto*").hasAuthority("OPERATOR")
					.requestMatchers(HttpMethod.DELETE, "/contacto/eliminarPorId/**").hasAuthority("ADMIN")
					.requestMatchers(HttpMethod.DELETE, "/contacto/eliminarPorEmail/**").hasAuthority("ADMIN")
					.anyRequest().permitAll())
			.httpBasic(Customizer.withDefaults());

		return http.build();
		
	}
	
	@Bean
	public BCryptPasswordEncoder encoder() {
		return new BCryptPasswordEncoder();
	}
}
