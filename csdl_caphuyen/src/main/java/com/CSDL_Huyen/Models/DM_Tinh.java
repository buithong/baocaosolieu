package com.CSDL_Huyen.Models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="DM_Tinh")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DM_Tinh {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long Id;
	@Column(length = 255)
	private String ma;
	@Column(length = 255)
	private String ten;
}
