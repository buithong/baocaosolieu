package com.CSDL_Huyen.Ulti;

import com.CSDL_Huyen.Payload.ApiResponse;
public interface AppConstants {
	String DEFAULT_PAGE_NUMBER = "1";
    String DEFAULT_PAGE_SIZE = "30";

    int MAX_PAGE_SIZE = 50;

    ApiResponse CREATE_SUCCESS = new ApiResponse(true, "CREATE_SUCCESS");
    ApiResponse CREATE_NAME_EXIST = new ApiResponse(false, "CREATE_NAME_EXIST");    
    
    ApiResponse UPDATE_NAME_EXIST = new ApiResponse(false, "UPDATE_NAME_EXIST");
    ApiResponse UPDATE_SUCCESS = new ApiResponse(true, "UPDATE_SUCCESS");
    ApiResponse UPDATE_FAILED = new ApiResponse(false, "UPDATE_FAILED");
    
    ApiResponse DELETE_SUCCESS = new ApiResponse(true, "DELETE_SUCCESS");
    ApiResponse DELETE_FAILED = new ApiResponse(false, "DELETE_FAILED");
    
    ApiResponse NOT_FOUND = new ApiResponse(false, "NOT_FOUND");
    
    ApiResponse CREATE_FAILED = new ApiResponse(false, "CREATE_FAILED");
    ApiResponse ID_NOT_FOUND = new ApiResponse(false, "ID_NOT_FOUND");
    
    String DEFAULT_KEYWORD = "";
	String DEFAULT_TYPE_SORT = "desc";
	String DEFAULT_ID = "0";
	String DEFAULT_PROPERTIES_SORT = "id";
	String DEFAULT_PROPERTIES_SORT_TEN = "ten";
	String DEFAULT_TYPE_SORT_TEN = "asc";
	
	
    String SORT_VALUE = "";
    String DEFAULT_ISHOATDONG="-1";
    String DEFAULT_BOOLEAN="false";
    String DEFAULT_BOOLEAN_TRUE="true";
    String DEFAULT_TYPE="tatca";
}
