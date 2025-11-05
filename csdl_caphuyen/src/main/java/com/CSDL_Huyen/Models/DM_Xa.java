package com.CSDL_Huyen.Models;

import jakarta.persistence.*;
import lombok.*;
@Entity
@Table(name="DM_Xa")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class DM_Xa {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long Id;
	@Column(length = 255)
	private String ma;
	@Column(length = 255)
	private String ten;
	@Column(length = 255, name = "matinh")
	private String maTinh;
	@Column(length = 255, name = "mahuyen")
	private String maHuyen;
}
