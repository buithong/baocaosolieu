package com.CSDL_Huyen.Models;

import java.util.HashSet;
import java.util.Set;

import org.springframework.context.annotation.Lazy;

import jakarta.persistence.*;
import lombok.*;
@Entity
@Table(name="hethong_nguoidung")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class HeThong_NguoiDung {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(length = 10000)
	private String avatar;
	
	@Column(length = 255,name = "diachi")
	private String diaChi;
	
	@Column(length = 255,name = "dienthoai")
	private String dienThoai;
	
	@Column(length = 255)
	private String emails;
	
	@Column(name = "gioitinh")
	private Boolean gioiTinh;
	
	@Column(length = 255,name = "holot")
	private String hoLot;
	
	@Column(length = 255,name = "hovaten")
	private String hoVaTen;
	
	@Column(length = 255,name = "iduser")
	private String idUser;
	
	@Column(name = "ishoatdong")
	private Boolean isHoatDong;
	
	@Column(length = 255,name = "mahuyen")
	private String maHuyen;
	
	
	private String ten;
	
	@Column(length = 255,name = "tenhuyen")
	private String tenHuyen;
	
	@Column(length = 255,name = "username")
	private String userName;
	
	@Column(name = "idcoquan")
	private Long idCoQuan;
	
	@Column(length = 255,name = "tendonviparent")
	private String tenDonViParent;
	
	@ManyToMany(fetch = FetchType.LAZY)
	@Lazy
	@JoinTable(name = "nguoidung_vaitro", joinColumns = @JoinColumn(name = "nguoidung_id"), inverseJoinColumns = @JoinColumn(name = "vaitro_id"))
	public Set<HeThong_VaiTro> vaiTros = new HashSet<>();

	@ManyToMany(fetch = FetchType.LAZY ,cascade = {CascadeType.PERSIST, CascadeType.MERGE})
	@JoinTable(name = "nguoidung_chucvu", joinColumns = @JoinColumn(name = "nguoidung_id"), inverseJoinColumns = @JoinColumn(name = "chucvu_id"))
	public Set<HeThong_ChucVu> chucVus = new HashSet<>();
	
	@ManyToOne
	@JoinColumn(name = "idhethongdonvi", nullable = false)
	private HeThong_DonVi heThongDonVi;
	
}
