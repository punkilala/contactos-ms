package com.contactos.configuracion;

import java.util.List;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.jdbc.datasource.DriverManagerDataSource;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import com.contactos.jwt.JWTAuthorizationFilter;

@EnableWebSecurity
@Configuration
public class SecurityConfig {

//	@Bean
//	public InMemoryUserDetailsManager userDetails () throws Exception{
//		List<UserDetails> users = List.of(
//				User.withUsername("user1").password("$2a$12$yOm6sbisTveEf8uih8qrReCBZWxmtrkgnbieRpiVL5eEfpEd9zbv.").authorities("USERS").build(),
//				User.withUsername("user2").password("$2a$12$yOm6sbisTveEf8uih8qrReCBZWxmtrkgnbieRpiVL5eEfpEd9zbv.").authorities("OPERATOR").build(),
//				User.withUsername("admin").password("$2a$12$yOm6sbisTveEf8uih8qrReCBZWxmtrkgnbieRpiVL5eEfpEd9zbv.").authorities("USERS, ADMIN").build()
//			);
//		return new InMemoryUserDetailsManager(users);
//		
//	}
//	
	@Bean
	public SecurityFilterChain filterChain (HttpSecurity http, AuthenticationManager authManager) throws Exception {
		
		http.csrf(cur->cur.disable())
			.authorizeHttpRequests(auth->
				auth.requestMatchers(HttpMethod.GET, "/contactos").hasAnyRole("USERS", "ADMIN")
					.requestMatchers(HttpMethod.POST, "/contacto*").hasAnyRole("OPERATOR", "ADMIN")
					.requestMatchers(HttpMethod.DELETE, "/contacto/eliminarPorId/**").hasRole("ADMIN")
					.requestMatchers(HttpMethod.DELETE, "/contacto/eliminarPorEmail/**").hasRole("ADMIN")
					.anyRequest().permitAll())
			.addFilter(new JWTAuthorizationFilter(authManager));
		

		return http.build();
		
	}
	
	@Bean
	public BCryptPasswordEncoder encoder() {
		return new BCryptPasswordEncoder();
	}
	
	
	
	@Bean
	public JdbcUserDetailsManager userBdd() {
		DriverManagerDataSource ds = new DriverManagerDataSource();
		ds.setDriverClassName("com.mysql.cj.jdbc.Driver");
		ds.setUrl("jdbc:mysql://localhost:3306/springsecurity?serverTimezone=UTC");
		ds.setUsername("root");
		ds.setPassword("2064");
		
		JdbcUserDetailsManager jdbc = new JdbcUserDetailsManager(ds);
		jdbc.setUsersByUsernameQuery("select user, pwd, enabled from users where user=?");
		jdbc.setAuthoritiesByUsernameQuery("select user, rol from roles where user=?");
		
		return jdbc;
		
	}
	
	@Bean
	public AuthenticationManager authenticationManager(AuthenticationConfiguration conf) throws Exception {
		return conf.getAuthenticationManager();
	}
}
