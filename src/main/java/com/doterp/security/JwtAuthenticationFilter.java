package com.doterp.security;

import java.io.IOException;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.doterp.mastertenant.config.DBContextHolder;
import com.doterp.util.JWTConstants;
import com.doterp.util.JwtTokenUtil;

import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.SignatureException;

@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private JwtTokenUtil jwtTokenUtil = new JwtTokenUtil();

    @Override
    protected void doFilterInternal(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, FilterChain filterChain) throws ServletException, IOException {
        String header = httpServletRequest.getHeader(JWTConstants.HEADER_STRING);
        String authToken = null;
        if (header != null && header.startsWith(JWTConstants.TOKEN_PREFIX)) {
        	try {
        		authToken = header.replace(JWTConstants.TOKEN_PREFIX,"");
        		
        		 if (!jwtTokenUtil.isTokenExpired(authToken)) {
        			 
        			 DBContextHolder.setCurrentDb(jwtTokenUtil.getAudienceFromToken(authToken));
        		 }else
        			 throw new RuntimeException("Falha na autenticação. Nome de usuário ou senha inválidos.");
                
            } catch (IllegalArgumentException ex) {
	        	throw new RuntimeException("Um erro ao obter o nome de usuário do token", ex);
	        } catch (ExpiredJwtException ex) {
	        	throw new RuntimeException("O token expirou e não é mais válido", ex);
	        } catch(SignatureException ex){
	        	throw new RuntimeException("Falha na autenticação. Nome de usuário ou senha inválidos.",ex);
	        }
        } else {
            logger.warn("Não foi possível encontrar a string do portador, ignorará o cabeçalho");
        }

        filterChain.doFilter(httpServletRequest, httpServletResponse);
    }
}