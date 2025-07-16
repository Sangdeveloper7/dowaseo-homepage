package com.withhelp.coomooz.common.exception;

import lombok.Getter;

@Getter
public class CustomException extends RuntimeException { // ErrorCode를 사용하여 특정 비즈니스 로직에서 발생하는 예외를 처리

    private final ErrorCode errorCode;

    public CustomException(ErrorCode errorCode) {
        super(errorCode.getMessage());
        this.errorCode = errorCode;
    }
}
