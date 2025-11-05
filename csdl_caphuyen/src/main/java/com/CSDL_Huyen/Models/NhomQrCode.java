package com.CSDL_Huyen.Models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "NhomQrCode")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class NhomQrCode {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    
    @Column(name = "tennhom")
    private String tenNhom;
    
    @Column(name = "idparent")
    private Integer idParent;
    
    @Column(name = "issudung")
    private Boolean isSuDung;
}
