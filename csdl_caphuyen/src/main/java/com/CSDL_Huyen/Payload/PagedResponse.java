package com.CSDL_Huyen.Payload;

import java.util.Collections;
import java.util.List;

import com.CSDL_Huyen.Common.ModelPage;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
public class PagedResponse<T> {
	private List<T> content;
	private int page;
	private int size;
	private long totalElements;
	private int totalPages;
	private boolean last;
	private String message;

	public PagedResponse(String message) {
		this(Collections.emptyList(), 0, 0, 0, 0, false,message);
	}

	public static <T> PagedResponse<T> empty(String message) {
		return new PagedResponse<>(Collections.emptyList(), 0, 0, 0, 0, false, message);
	}
}
