package com.contactos.jwt;

import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import static com.contactos.constats.ConstantsContacto.*;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.HttpServletRequest;

public class JwtUtils {
	
	public static String getToken(Authentication auth) {
		
		String jwtToken = Jwts.builder()
				.setIssuedAt(new Date())
				.setSubject(auth.getName())
				.claim("authorities", auth.getAuthorities().stream()
						.map(GrantedAuthority:: getAuthority)
						.collect(Collectors.toList()))
				.setExpiration(new Date(System.currentTimeMillis() + TIEMPO_VIDA))
				.signWith(Keys.hmacShaKeyFor(CLAVE.getBytes()))
				.compact();
								
		
		return jwtToken;
		
	}
	
	//obtener los datos de usuario de un token
	public static UsernamePasswordAuthenticationToken getAuthenticacion(HttpServletRequest req) {
		String token = req.getHeader(ENCABEZADO);
		UsernamePasswordAuthenticationToken result = null;
		
		Claims claims = Jwts.parserBuilder()
				.setSigningKey(CLAVE.getBytes())
				.build()
				.parseClaimsJws(token.replace(PREFIJO_TOKEN, ""))
				.getBody();
		String user = claims.getSubject();
		List<String> authorities = (List<String>) claims.get("authorities");
		
		if(null != user) {
			result =  new UsernamePasswordAuthenticationToken(user, null, authorities.stream()
					.map(SimpleGrantedAuthority:: new)
					.collect(Collectors.toList()));
		}
		return result;
		
	}

}
