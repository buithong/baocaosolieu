package com.CSDL_Huyen.Security.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.CSDL_Huyen.HeThong.Repository.HeThongNguoiDungRepository;
import com.CSDL_Huyen.Models.HeThong_NguoiDung;
import com.CSDL_Huyen.Security.CustomUserDetails;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private HeThongNguoiDungRepository ht_nguoidungrp;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        HeThong_NguoiDung user = ht_nguoidungrp.findByEmails(username);
        if (user == null) {
            throw new UsernameNotFoundException("Token Không còn quyền truy cập nữa");
        }
        return new CustomUserDetails(user);
    }
}
