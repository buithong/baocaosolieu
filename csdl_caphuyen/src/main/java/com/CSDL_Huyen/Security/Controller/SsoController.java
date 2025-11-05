package com.CSDL_Huyen.Security.Controller;

import java.net.URI;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.repository.query.Param;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.security.web.authentication.logout.SecurityContextLogoutHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.CSDL_Huyen.HeThong.Repository.HeThongNguoiDungRepository;
import com.CSDL_Huyen.Models.HeThong_NguoiDung;
import com.CSDL_Huyen.Security.Service.JwtTokenService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@RestController
@RequestMapping("/api")
public class SsoController {
	@Value("${sso.nameApplication}")
	public String nameAllows;
	
	private final JwtTokenService jwtTokenService;
	private final HeThongNguoiDungRepository ht_nguoidungrp;
	

	/**
	 * @param jwtTokenService
	 * @param ht_nguoidungrp
	 */
	public SsoController(JwtTokenService jwtTokenService, HeThongNguoiDungRepository ht_nguoidungrp) {
		this.jwtTokenService = jwtTokenService;
		this.ht_nguoidungrp = ht_nguoidungrp;
	}

	@GetMapping("/gettoken")
	public ResponseEntity<?> getToken(@AuthenticationPrincipal OidcUser oidcUser) {
	
		if (oidcUser == null) {
			String loginUrl = "/oauth2/authorization/wso2";
			HttpHeaders headers = new HttpHeaders();
			headers.setLocation(URI.create(loginUrl));
			return new ResponseEntity<>(headers, HttpStatus.SEE_OTHER);
		}

		Map<String, Object> ssoAllows = oidcUser.getAttributes();
		List<String> getGroup = (List<String>) ssoAllows.get("groups");
		if (getGroup == null || !getGroup.contains("Application/"+ nameAllows)) {
			return ResponseEntity.status(403).body("Account not authorized");
		}

		HeThong_NguoiDung validuser = ht_nguoidungrp.findByEmails(oidcUser.getSubject());
		if (validuser != null) {
			String token = jwtTokenService.generateToken(oidcUser);
			TokenResponse tkrs = new TokenResponse(token, "Bearer");
			return ResponseEntity.ok(tkrs);
		} else {
			return ResponseEntity.status(403).body("Account not authorized");
		}
	}

	@GetMapping("/logout")
	public ResponseEntity<?> logoutAndRedirect(@RequestParam(name = "urlRedirect" , required = false)String urlRedirect, HttpServletRequest request, HttpServletResponse response,
			@AuthenticationPrincipal OidcUser oidcUser) {
		if (oidcUser != null) {
			if(urlRedirect == null) {
				return ResponseEntity.status(405).body("Please provide the necessary parameters to redirect to the login page");
			}
			Authentication auth = SecurityContextHolder.getContext().getAuthentication();
			if (auth != null) {
				new SecurityContextLogoutHandler().logout(request, response, auth);
			}
			
			String idToken = oidcUser.getIdToken().getTokenValue();
			String logoutUrl = "https://sso.quangnam.gov.vn/oidc/logout?id_token_hint=" + idToken
					+ "&post_logout_redirect_uri=" + urlRedirect;
			return ResponseEntity.status(HttpStatus.FOUND).header(HttpHeaders.LOCATION, logoutUrl).build();
		} else {
			return (ResponseEntity<?>) ResponseEntity.status(HttpStatus.BAD_REQUEST);
		}
	}
}

record TokenResponse(String Accesstoken, String type) {
}
