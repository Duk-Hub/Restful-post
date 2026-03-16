package com.restapi.global.response;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.restapi.global.exception.ErrorCode;

import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ErrorResponse(
        String code,
        String message,
        List<FieldViolation> fieldErrors
) {
    public static ErrorResponse of(ErrorCode code) {
        return new ErrorResponse(code.name(), code.getMessage(), null);
    }

    public static ErrorResponse of(ErrorCode code, List<FieldViolation> fieldErrors) {
        return new ErrorResponse(code.name(), code.getMessage(), fieldErrors);
    }
}
