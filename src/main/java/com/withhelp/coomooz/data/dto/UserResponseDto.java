package com.withhelp.coomooz.data.dto;

import com.withhelp.coomooz.data.entity.User;
import lombok.Getter;

public class UserResponseDto {

    @Getter
    public static class RegisterDto {
        private final Long id;
        private final String loginId;

        public RegisterDto(User user) {
            this.id = user.getId();
            this.loginId = user.getLoginId();
        }
    }
}
