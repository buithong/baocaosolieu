package com.CSDL_Huyen.Models;

import jakarta.persistence.*;
import lombok.*;
@Entity
@Table(name ="hethong_quyen")
@AllArgsConstructor
@NoArgsConstructor
@Data

public class HeThong_Quyen {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long Id;
	
	@Column(name = "maquyen")
	private String maQuyen;
	@Column(length = 255,name = "tenquyen")
	private String tenQuyen;
	
	@Column(name = "ishoatdong")
	private Boolean isHoatDong;
}
