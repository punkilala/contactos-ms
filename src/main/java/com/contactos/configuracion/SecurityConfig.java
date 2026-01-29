package com.contactos.configuracion;


import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;


import lombok.RequiredArgsConstructor;

@EnableWebSecurity
@Configuration
@RequiredArgsConstructor

public class SecurityConfig {
	private final JwtOauthConverter jwtAuthConverter; 

	@Bean
	public SecurityFilterChain filterChain (HttpSecurity http) throws Exception {
		
		http.csrf(cur->cur.disable())
			.authorizeHttpRequests(auth->
				auth.requestMatchers(HttpMethod.GET, "/contactos").hasAnyRole("USERS", "ADMIN")
					.requestMatchers(HttpMethod.POST, "/contacto*").hasAnyRole("OPERATOR", "ADMIN")
					.requestMatchers(HttpMethod.DELETE, "/contacto/eliminarPorId/**").hasRole("ADMIN")
					.requestMatchers(HttpMethod.DELETE, "/contacto/eliminarPorEmail/**").hasRole("ADMIN")
					.anyRequest().permitAll())
			.oauth2ResourceServer(oauth2ResourceServer->
        	oauth2ResourceServer.jwt(jwt->jwt
                    .jwtAuthenticationConverter(jwtAuthConverter)))                                             
                    .sessionManagement(sessionManagement->
                          sessionManagement.sessionCreationPolicy(SessionCreationPolicy.STATELESS));
		

		return http.build();
		
	}
	
	
}
