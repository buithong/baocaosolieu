package com.CSDL_Huyen.Payload;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ApiIsResponse {
    private Boolean success;
   	private String message;
}
