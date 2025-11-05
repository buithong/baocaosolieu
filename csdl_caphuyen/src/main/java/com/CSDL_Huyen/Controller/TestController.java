	package com.CSDL_Huyen.Controller;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.expression.ParseException;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.CSDL_Huyen.Common.ModelPage;
import com.CSDL_Huyen.HeThong.Repository.HeThongNguoiDungRepository;
import com.CSDL_Huyen.Models.HeThong_NguoiDung;
import com.nimbusds.jwt.SignedJWT;

@RestController
@RequestMapping("/api")
public class TestController {
	@Autowired
	private HeThongNguoiDungRepository htndDungRepository;
	
	@GetMapping("/test")
	public ResponseEntity<?> getTest() {
		return ResponseEntity.ok("đã xác thực");
	}
	@GetMapping("/public")
	public ResponseEntity<?> getPublic() {
		return ResponseEntity.ok("public1");
	}
	@GetMapping("/public/2")
	public ResponseEntity<?>  getPublic2() {
		System.out.println("localdatetime" +  LocalDateTime.now());
		return ResponseEntity.ok("bây giờ là :" +LocalDateTime.now());
	}
	@PostMapping("/test")
	public ResponseEntity<?> testpost() {
		return ResponseEntity.ok("đã xác thực post");
	}


}
