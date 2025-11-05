package com.CSDL_Huyen.Dto;

import lombok.Data;

@Data
public class DonViDto {
	public Long Id;
	public Integer cap;
	public Boolean isDonVi;
	public Boolean isSuDung;
	public Integer level;
	public Long parentId;
	public String tenDonVi;
	public Integer thuTu ;
	public Boolean isBanTiepDan;
	public Boolean isNoiVu;
	public String maHuyen;
	public String maDinhDanh;
}
