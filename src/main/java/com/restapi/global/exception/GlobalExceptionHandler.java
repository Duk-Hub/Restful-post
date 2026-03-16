package com.restapi.global.exception;

import com.restapi.global.response.ApiResponse;
import com.restapi.global.response.ErrorResponse;
import com.restapi.global.response.FieldViolation;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.NonNull;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(CustomException.class)
    public ResponseEntity<ApiResponse<ErrorResponse>> handleCustomException(CustomException e){
        ErrorCode errorCode = e.getErrorCode();
        log.warn("비즈니스 에러 발생 code={},message={}",e.getErrorCode(),e.getMessage());

        return ResponseEntity.status(errorCode.getHttpStatus())
                .body(ApiResponse.fail(ErrorResponse.of(errorCode)));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<ErrorResponse>> handleMethodArgumentNotValidException(MethodArgumentNotValidException e){
        ErrorCode errorCode = ErrorCode.INVALID_INPUT_VALUE;

        List<FieldViolation> fieldErrors = extractFieldErrors(e);

        return ResponseEntity.status(errorCode.getHttpStatus())
                .body(ApiResponse.fail(ErrorResponse.of(errorCode,fieldErrors)));
    }

    @ExceptionHandler(Exception.class)
    public  ResponseEntity<ApiResponse<ErrorResponse>> handleException(Exception e){
        ErrorCode errorCode = ErrorCode.INTERNAL_SERVER_ERROR;
        log.error("서버 오류 발생",e);

        return ResponseEntity.status(errorCode.getHttpStatus())
                .body(ApiResponse.fail(ErrorResponse.of(errorCode)));
    }

    private static @NonNull List<FieldViolation> extractFieldErrors(MethodArgumentNotValidException e) {
        return e.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(fieldError -> new FieldViolation(
                        fieldError.getField(),
                        fieldError.getDefaultMessage()))
                .toList();
    }
}
