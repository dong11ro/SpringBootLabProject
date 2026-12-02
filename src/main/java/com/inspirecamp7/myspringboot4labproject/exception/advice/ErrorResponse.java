package com.inspirecamp7.myspringboot4labproject.exception.advice;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.time.LocalDateTime;

// 일반 오류 응답 형식
@Getter
@AllArgsConstructor
public class ErrorResponse {
    private int status;
    private String message;
    private LocalDateTime timestamp;
}
