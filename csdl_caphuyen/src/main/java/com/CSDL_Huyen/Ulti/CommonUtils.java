package com.CSDL_Huyen.Ulti;

import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.CSDL_Huyen.Models.HeThong_NguoiDung;
import com.CSDL_Huyen.Models.HeThong_VaiTro;
import com.CSDL_Huyen.Security.Service.JwtTokenService;

import jakarta.servlet.http.HttpServletRequest;
@Component
public class CommonUtils {
	@Autowired
	private JwtTokenService jwtTokenService;
	@Autowired
	private HttpServletRequest request;

	public Boolean checkVaiTro(String tenVaiTro) {
		String headerValue = request.getHeader("Authorization");
		HeThong_NguoiDung user = jwtTokenService.getMe(headerValue);
		if (user == null) {
			return false;
		}
		Set<HeThong_VaiTro> vaitro = user.getVaiTros(); 
		for(HeThong_VaiTro vt : vaitro) {
			if(vaitro != null && vt.getTenVaiTro().equals(tenVaiTro)) {
				 return true;
			}
		}
		return false;
	}
}
