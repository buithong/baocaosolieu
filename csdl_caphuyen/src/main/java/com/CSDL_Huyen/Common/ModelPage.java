package com.CSDL_Huyen.Common;

import java.util.Collections;
import java.util.List;

import com.CSDL_Huyen.Models.HeThong_NguoiDung;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ModelPage {
	private List<?> content;
	private int currentPage;
	private long totalItems;
	private int totalPages;
	private String message;

	public ModelPage(String errorMessage) {
		this(Collections.emptyList(), 0, 0L, 0, errorMessage);
	}

	public static ModelPage empty(String message) {
		return new ModelPage(Collections.emptyList(), 0, 0L, 0, message);
	}		
}
