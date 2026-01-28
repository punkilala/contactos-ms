package com.contactos.jwt;

import java.io.IOException;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;
import static com.contactos.constats.ConstantsContacto.*;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class JWTAuthorizationFilter extends BasicAuthenticationFilter {

	public JWTAuthorizationFilter(AuthenticationManager authenticationManager) {
		super(authenticationManager);
	}
	
	@Override
	protected void doFilterInternal(HttpServletRequest req, HttpServletResponse response, FilterChain chain) throws IOException, ServletException{
			String header = req.getHeader(ENCABEZADO);
			//si no hay token en la cabecera pasamos en control a Spring Security
			if(header == null || !header.startsWith(PREFIJO_TOKEN)) {
				chain.doFilter(req, response);
				return;
			}
			
			//obtenemos los datos del usuario a partir del token
			UsernamePasswordAuthenticationToken authentication = JwtUtils.getAuthenticacion(req);
			//los datos del user se almacenan en el contexto de seguridad para que se encarge de la validacion Spring Security
			SecurityContextHolder.getContext().setAuthentication(authentication);
			chain.doFilter(req, response);
			
	}

}
