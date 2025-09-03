package com.stdmanagment.school.config;

import java.io.IOException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.stdmanagment.school.service.JwtService;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
@Component
public class JwtFilter extends  OncePerRequestFilter {

	@Autowired
	private JwtService jwtService;
	@Autowired
	private UserDetailsService userDetailsService;
	
	private static final Logger logger = LoggerFactory.getLogger(JwtFilter.class);
	
	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		//String authHeader=request.getHeader("Authentication");
		String authHeader = request.getHeader("Authorization");

		String token=null;
		String username=null;
		if(authHeader!= null && authHeader.startsWith("Bearer "))
		{
			token = authHeader.substring(7).trim();
			try {
                username = jwtService.extractUserName(token);
            } catch (Exception e) {
                logger.error("Invalid JWT: {}", e.getMessage());
            }
		}
		if(username!=null && SecurityContextHolder.getContext().getAuthentication()== null) {
			UserDetails userDetails= userDetailsService.loadUserByUsername(username);
			boolean validate=jwtService.validateToken(token, userDetails);
			if(validate)
			{
				UsernamePasswordAuthenticationToken usernamePassAuthToken=new UsernamePasswordAuthenticationToken(userDetails, null,userDetails.getAuthorities());
				usernamePassAuthToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
				SecurityContextHolder.getContext().setAuthentication(usernamePassAuthToken);  //set the token to SecurityContextHolder
			}
		}
		filterChain.doFilter(request, response);
	}
		

}
