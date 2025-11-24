/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so.examenesacademicos.Infraestructure.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jws;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Collections;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

/**
 *
 * @author navid
 */
public class JwtAuthenticationFilter extends OncePerRequestFilter{
    private final JwtProvedor jwtProvedor;

    public JwtAuthenticationFilter(JwtProvedor jwtProvedor) { 
        this.jwtProvedor = jwtProvedor;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain)
        throws ServletException, IOException {

        String header = request.getHeader("Authorization");
        if (header != null && header.startsWith("Bearer ")) {
            String token = header.substring(7);
            try {
                Jws<Claims> claims = jwtProvedor.parseToken(token);
                String email = claims.getBody().getSubject();
                String rol = (String) claims.getBody().get("rol");
                var auth = new UsernamePasswordAuthenticationToken(email, null,
                        Collections.singleton(new SimpleGrantedAuthority("ROLE_" + rol)));
                SecurityContextHolder.getContext().setAuthentication(auth);
            } catch (Exception ex) {
                // token inválido -> limpiar contexto
                SecurityContextHolder.clearContext();
            }
        }
        chain.doFilter(request, response);
    }
}
