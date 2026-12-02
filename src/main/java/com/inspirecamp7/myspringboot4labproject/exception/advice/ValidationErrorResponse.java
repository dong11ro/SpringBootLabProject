package com.inspirecamp7.myspringboot4labproject.exception.advice;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.Map;

// 입력 검증 오류 응답 형식: 어느 필드가 왜 틀렸는지 errors 에 담는다
@Getter
@AllArgsConstructor
public class ValidationErrorResponse {
    private int status;
    private String message;
    private LocalDateTime timestamp;
    private Map<String, String> errors;
}
