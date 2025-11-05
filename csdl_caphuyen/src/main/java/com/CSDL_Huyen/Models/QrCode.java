package com.CSDL_Huyen.Models;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "QrCode")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class QrCode {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    
    @Column(name = "tenqr")
    private String tenQr;
    
    @Column(name = "linkqr")
    private String linkQr;
    
    @Column(name = "linklogo")
    private String linkLogo;
    
    @Column(name = "mamauqr")
    private String maMauQr;
    
    @Column(name = "kichthuoc")
    private Integer kichThuoc;
    
    @Column(name = "isvinhvien")
    private Boolean isVinhVien;
    
    @Column(name = "hanhienthi")
    private LocalDateTime hanHienThi;
    
    @Column(name = "qrcodebyte64")
    private String qrCodeByte64;
    
    @Column(name = "mota")
    private String moTa;

    @ManyToOne
    @JoinColumn(name = "nhomqrcode_id" ,nullable = false)
    private NhomQrCode idNhomQrCode;
}

