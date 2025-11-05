package com.CSDL_Huyen.Security.Service;

import java.util.Date;
import javax.crypto.SecretKey;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestHeader;

import com.CSDL_Huyen.HeThong.Repository.HeThongNguoiDungRepository;
import com.CSDL_Huyen.Models.HeThong_NguoiDung;

import aj.org.objectweb.asm.commons.Method;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.http.HttpServletRequest;

@Service
public class JwtTokenService {

	@Value("${jwt.secret}")
	private String jwtSecret;

	@Value("${jwt.expiration}")
	private long jwtExpiration;

	@Autowired
	private HeThongNguoiDungRepository ht_nguoidungrp;

	public String generateToken(OidcUser oidcUser) {
		String sub = oidcUser.getSubject();
		HeThong_NguoiDung user = ht_nguoidungrp.findByEmails(sub);
		Date now = new Date();
		Date expiryDate = new Date(now.getTime() + jwtExpiration);
		SecretKey key = Keys.hmacShaKeyFor(jwtSecret.getBytes());

		return Jwts.builder().setSubject(user.getEmails()).claim("avatar", user.getAvatar())
				.claim("diaChi", user.getDiaChi()).claim("dienThoai", user.getDienThoai())
				.claim("gioiTinh", user.getGioiTinh()).claim("hoLot", user.getHoLot())
				.claim("hoVaTen", user.getHoVaTen()).claim("id", user.getId()).claim("idCoQuan", user.getIdCoQuan())
				.claim("idUser", user.getIdUser()).claim("isHoatDong", user.getIsHoatDong())
				.claim("maHuyen", user.getMaHuyen()).claim("ten", user.getTen())
				.claim("tenDonViParent", user.getTenDonViParent()).claim("tenHuyen", user.getTenHuyen())
				.claim("userName", user.getUserName()).claim("heThongDonVi", user.getHeThongDonVi()).setIssuedAt(now)
				.setExpiration(expiryDate).signWith(key).compact();
	}

	public boolean validateToken(String token) {
		try {
			SecretKey key = Keys.hmacShaKeyFor(jwtSecret.getBytes());
			Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token);
			return true;
		} catch (Exception e) {
			return false;
		}
	}

	public Claims getClaimsFromToken(String token) {
		SecretKey key = Keys.hmacShaKeyFor(jwtSecret.getBytes());
		return Jwts.parserBuilder().setSigningKey(key).build().parseClaimsJws(token).getBody();
	}

	public String getEmailFromJWT(String token) {
		return Jwts.parserBuilder().setSigningKey(jwtSecret.getBytes()).build().parseClaimsJws(token).getBody()
				.getSubject();
	}

	public String getJwtFromRequest(HttpServletRequest request) {
		String bearerToken = request.getHeader("Authorization");
		if (bearerToken != null && bearerToken.startsWith("Bearer ")) {
			return bearerToken.substring(7);
		}
		return null;
	}
	
	public HeThong_NguoiDung getMe(String token) {
		String parsetoken = token.substring(7);
		String getemail = getEmailFromJWT(parsetoken);
		HeThong_NguoiDung user = ht_nguoidungrp.findByEmails(getemail);
		if (getemail == null || user == null) {
			return null;
		}
		return user;
	}
}
