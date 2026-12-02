package com.inspirecamp7.myspringboot4labproject.exception.advice;

import com.inspirecamp7.myspringboot4labproject.exception.BusinessException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

// 모든 컨트롤러에서 던져진 예외를 한곳에서 받아 일관된 오류 응답으로 바꾼다
@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    // 비즈니스 예외: 예외에 담긴 상태 코드(404, 409 등)와 메시지를 그대로 응답
    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ErrorResponse> handleBusinessException(BusinessException ex) {
        log.error(ex.getMessage(), ex);
        ErrorResponse response = new ErrorResponse(ex.getHttpStatus().value(), ex.getMessage(), LocalDateTime.now());
        return ResponseEntity.status(ex.getHttpStatus()).body(response);
    }

    // 검증 예외: @Valid 검사에 실패한 필드별 메시지를 모아서 400 응답
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ValidationErrorResponse> handleValidationExceptions(MethodArgumentNotValidException ex) {
        log.error(ex.getMessage(), ex);
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult()
                .getAllErrors()
                .forEach(error -> errors.put(((FieldError) error).getField(), error.getDefaultMessage()));

        ValidationErrorResponse response = new ValidationErrorResponse(
                HttpStatus.BAD_REQUEST.value(), "입력항목 검증 오류", LocalDateTime.now(), errors);
        return ResponseEntity.badRequest().body(response);
    }

    // JSON 형식 오류 (숫자 자리에 문자열, 날짜 형식 오류 등)
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErrorResponse> handleNotReadableException(HttpMessageNotReadableException ex) {
        log.error(ex.getMessage(), ex);
        ErrorResponse response = new ErrorResponse(
                HttpStatus.BAD_REQUEST.value(), "요청 본문(JSON) 형식이 올바르지 않습니다", LocalDateTime.now());
        return ResponseEntity.badRequest().body(response);
    }

    // 그 밖의 예상하지 못한 오류
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ErrorResponse> handleRuntimeException(RuntimeException ex) {
        log.error(ex.getMessage(), ex);
        ErrorResponse response = new ErrorResponse(
                HttpStatus.INTERNAL_SERVER_ERROR.value(), ex.getMessage(), LocalDateTime.now());
        return ResponseEntity.internalServerError().body(response);
    }
}
