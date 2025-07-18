package com.withhelp.coomooz.controller;

import com.withhelp.coomooz.data.dto.SignInResultDto;
import com.withhelp.coomooz.data.dto.UserRequestDto;
import com.withhelp.coomooz.data.dto.UserResponseDto;
import com.withhelp.coomooz.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/admin") // 관리자 관련 API 경로
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/sign-up")
    public ResponseEntity<UserResponseDto.RegisterDto> signUp(@RequestBody UserRequestDto.RegisterDto registerDto) {
        UserResponseDto.RegisterDto registeredUser = userService.signUp(registerDto);
        return ResponseEntity.status(HttpStatus.CREATED).body(registeredUser);
    }

    @PostMapping("/sign-in")
    public ResponseEntity<SignInResultDto> signIn(@RequestBody UserRequestDto.LoginDto loginDto) {
        SignInResultDto signInResult = userService.signIn(loginDto);
        return ResponseEntity.ok(signInResult);
    }

    @PostMapping("/reset-password")
    public ResponseEntity<Void> resetPassword(@RequestBody UserRequestDto.ResetPasswordDto resetPasswordDto) {
        userService.resetPassword(resetPasswordDto);
        return ResponseEntity.ok().build();
    }
}
