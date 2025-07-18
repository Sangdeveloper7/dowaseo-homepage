package com.withhelp.coomooz.data.dto;

import lombok.Getter;
import lombok.NoArgsConstructor;

public class UserRequestDto {

    @Getter
    @NoArgsConstructor
    public static class RegisterDto {
        private String loginId;
        private String password;
        private String hint;
    }

    @Getter
    @NoArgsConstructor
    public static class LoginDto {
        private String loginId;
        private String password;
    }

    @Getter
    @NoArgsConstructor
    public static class ResetPasswordDto {
        private String loginId;
        private String hint;
        private String newPassword;
    }
}
