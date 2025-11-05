package com.CSDL_Huyen.Models;

import java.util.List;

import jakarta.persistence.*;
import lombok.*;
@Entity
@Table(name="hethong_donvi")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class HeThong_DonVi {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long Id;
	
	private Integer cap;
	
	@Column(name = "isdonvi")
	private Boolean isDonVi;
	
	@Column(name = "issudung")
	private Boolean isSuDung;
	
	private Integer level;
	
	@Column(name = "parentid")
	private Long parentId;
	
	@Column(length = 255,name = "tendonvi")
	private String tenDonVi;
	
	@Column(name = "thutu")
	private Integer thuTu ;
	
	@Column(name = "isbantiepdan")
	private Boolean isBanTiepDan;
	
	@Column(name = "isnoivu")
	private Boolean isNoiVu;
	
	@Column(length = 255,name = "mahuyen")
	private String maHuyen;//ma cuc thong ke
	
	@Column(length = 255,name = "madinhdanh")
	private String maDinhDanh;
	
	@Transient
    private List<HeThong_DonVi> children;
}
