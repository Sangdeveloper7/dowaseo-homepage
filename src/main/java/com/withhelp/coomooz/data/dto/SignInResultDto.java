package com.withhelp.coomooz.data.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

public class SignInResultDto {

    @Getter
    @NoArgsConstructor
    @AllArgsConstructor
    public static class TokenInfo {
        private String accessToken;
        private String refreshToken;
    }

    private boolean success;
    private int code;
    private String msg;
    private TokenInfo tokenInfo;

    public SignInResultDto(boolean success, int code, String msg, TokenInfo tokenInfo) {
        this.success = success;
        this.code = code;
        this.msg = msg;
        this.tokenInfo = tokenInfo;
    }

    public SignInResultDto(boolean success, int code, String msg) {
        this.success = success;
        this.code = code;
        this.msg = msg;
    }

    public boolean isSuccess() {
        return success;
    }

    public int getCode() {
        return code;
    }

    public String getMsg() {
        return msg;
    }

    public TokenInfo getTokenInfo() {
        return tokenInfo;
    }
}
