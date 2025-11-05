package com.CSDL_Huyen.Models;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.*;
import lombok.*;
@Entity
@Table(name ="hethong_vaitro")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class HeThong_VaiTro {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long Id;
	
	@Column(name = "ishoatdong")
	private Boolean isHoatDong;
	
	@Column(length = 255,name = "mavaitro")
	private String maVaiTro;
	
	@Column(name = "parentvaitro")
	private Long parentVaiTro;
	
	@Column(length = 255,name = "tenvaitro")
	private String tenVaiTro;

	@ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(name = "vaitro_quyen",
            joinColumns = @JoinColumn(name = "vaitro_id"),
            inverseJoinColumns = @JoinColumn(name = "quyen_id"))
    private Set<HeThong_Quyen> quyens = new HashSet<>();
}
