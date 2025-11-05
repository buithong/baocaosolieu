package com.CSDL_Huyen.Models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="DM_Huyen")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class DM_Huyen {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long Id;
	@Column(length = 255)
	private String ma;
	@Column(length = 255)
	private String ten;
	@Column(length = 255, name = "matinh")
	private String maTinh;
}
