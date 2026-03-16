package com.restapi.global.response;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ApiResponse<T>(
        boolean success,
        T data,
        ErrorResponse errors
) {
    public static <T> ApiResponse<T> success(T data){
        return new ApiResponse<T>(true, data, null);
    }

    public static <T> ApiResponse<T> fail(ErrorResponse errors){
        return new ApiResponse<T>(false, null, errors);
    }
}
