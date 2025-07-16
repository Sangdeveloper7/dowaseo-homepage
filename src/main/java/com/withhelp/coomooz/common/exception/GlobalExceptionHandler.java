package com.withhelp.coomooz.common.exception;

import com.withhelp.coomooz.common.response.ErrorResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;

@RestControllerAdvice
public class GlobalExceptionHandler { //  애플리케이션 전역에서 발생하는 예외들을 중앙 집중식으로 처리하는 클래스 , @RestControllerAdvice 어노테이션을 사용하여
    // 모든 @Controller 또는 @RestController에서 발생하는 예외를 가로채 처리

    @ExceptionHandler(UnauthorizedAccessException.class)
    public ResponseEntity<ErrorResponse> handleUnauthorizedAccessException(UnauthorizedAccessException ex, WebRequest request) {
        ErrorResponse errorResponse = ErrorResponse.builder()
                .status(HttpStatus.FORBIDDEN.value())
                .error(HttpStatus.FORBIDDEN.getReasonPhrase())
                .message(ex.getMessage())
                .path(request.getDescription(false).replace("uri=", ""))
                .build();
        return new ResponseEntity<>(errorResponse, HttpStatus.FORBIDDEN);
    }

    // 다른 예외 처리 핸들러들을 여기에 추가할 수 있습니다.
}
