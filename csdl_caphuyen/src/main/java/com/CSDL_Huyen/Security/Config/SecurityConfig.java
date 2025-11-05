package com.CSDL_Huyen.Security.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.firewall.HttpFirewall;
import org.springframework.security.web.firewall.StrictHttpFirewall;
import com.CSDL_Huyen.Security.JwtAuthenticationFilter;

import jakarta.servlet.http.HttpServletResponse;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

	private final JwtAuthenticationFilter jwtAuthenticationFilter;

	public SecurityConfig(JwtAuthenticationFilter jwtAuthenticationFilter) {
		this.jwtAuthenticationFilter = jwtAuthenticationFilter;
	}

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
		http.csrf(csrf -> csrf.disable())
				.authorizeHttpRequests(
						auth -> auth.requestMatchers("/", "/api/gettoken", "/api/logout", "api/public/**","/oauth2/authorization/wso2").permitAll()
								.anyRequest().authenticated())
				.exceptionHandling(exceptionHandling -> exceptionHandling
						.authenticationEntryPoint((request, response, authException) -> {
							System.err.println("Error authException: " + authException.getMessage());
							response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
							response.setContentType("application/json");
							response.getWriter()
									.write("{\"error\": \"Error Api\", \"message\": \"Check API link, Method, Type Data or API error" + "" + "\"}");
						}).accessDeniedHandler((request, response, accessDeniedException) -> {
							System.err.println("Error accessDeniedException: " + accessDeniedException.getMessage());
							response.setStatus(HttpServletResponse.SC_FORBIDDEN);
							response.setContentType("application/json");
							response.getWriter().write("{\"error\": \"Forbidden\", \"message\": \"Access Denied\"}");
						}))
				.oauth2Login(oauth2 -> oauth2.loginPage("/oauth2/authorization/wso2").defaultSuccessUrl("/"))
				.addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
		return http.build();

	}
}