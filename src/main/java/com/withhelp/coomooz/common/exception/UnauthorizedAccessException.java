package com.withhelp.coomooz.common.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.FORBIDDEN)
public class UnauthorizedAccessException extends RuntimeException { // 관리자 권한이 없는 사용자가 관리자 페이지에 접속하려고 했을 경우 403
    public UnauthorizedAccessException(String message) {
        super(message);
    }
}
