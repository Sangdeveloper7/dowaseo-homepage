package com.withhelp.coomooz.common.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
@AllArgsConstructor
public enum ErrorCode { // 애플리케이션에서 발생할 수 있는 다양한 에러 상황에 대한 코드, HTTP 상태, 메시지를 정의

    // Common
    INVALID_INPUT_VALUE(HttpStatus.BAD_REQUEST, "C001", "Invalid Input Value"),
    METHOD_NOT_ALLOWED(HttpStatus.METHOD_NOT_ALLOWED, "C002", "Method Not Allowed"),
    HANDLE_ACCESS_DENIED(HttpStatus.FORBIDDEN, "C003", "Access Denied"),
    INTERNAL_SERVER_ERROR(HttpStatus.INTERNAL_SERVER_ERROR, "C004", "Server Error"),

    // Example Specific
    MEMBER_NOT_FOUND(HttpStatus.NOT_FOUND, "M001", "Member not found"),
    ANNOUNCEMENT_NOT_FOUND(HttpStatus.NOT_FOUND, "A001", "Announcement not found"),
    BUSINESS_NOT_FOUND(HttpStatus.NOT_FOUND, "B001", "Business not found"),
    INTRODUCE_NOT_FOUND(HttpStatus.NOT_FOUND, "I001", "Introduce not found"),
    MAIN_NOT_FOUND(HttpStatus.NOT_FOUND, "M002", "Main content not found"),
    REVIEW_NOT_FOUND(HttpStatus.NOT_FOUND, "R001", "Review not found"),
    // Add more specific error codes as needed
    ;

    private final HttpStatus status;
    private final String code;
    private final String message;
}
