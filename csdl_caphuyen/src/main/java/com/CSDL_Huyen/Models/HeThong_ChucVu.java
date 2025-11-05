package com.CSDL_Huyen.Models;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "hethong_chucvu")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class HeThong_ChucVu {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long Id;

	@Column(name = "ischuyentrach")
	private Boolean isChuyenTrach;
	
	@Column(name = "islanhdao")
	private Boolean isLanhDao;
	
	@Column(name = "issudung")
	private Boolean isSuDung;
	
	@Column(length = 255,name = "machucvu")
	private String maChucVu;

	@Column(length = 255,name = "tenchucvu")
	private String tenChucVu;
	
	@Column(name = "thutu")
	private Integer thuTu;
//
//	@ManyToMany(mappedBy = "chucVus",cascade = {CascadeType.PERSIST, CascadeType.MERGE})
//	public Set<HeThong_NguoiDung> heThongNguoiDungs = new HashSet<>();
}
