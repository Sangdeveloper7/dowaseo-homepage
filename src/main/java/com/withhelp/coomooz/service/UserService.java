package com.withhelp.coomooz.service;

import com.withhelp.coomooz.common.exception.DuplicateUserException;
import com.withhelp.coomooz.common.exception.PasswordNotMatchException;
import com.withhelp.coomooz.common.exception.UserNotFoundException;
import com.withhelp.coomooz.config.security.JwtTokenProvider;
import com.withhelp.coomooz.data.dto.SignInResultDto;
import com.withhelp.coomooz.data.dto.UserRequestDto;
import com.withhelp.coomooz.data.dto.UserResponseDto;
import com.withhelp.coomooz.data.entity.Role;
import com.withhelp.coomooz.data.entity.User;
import com.withhelp.coomooz.data.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider jwtTokenProvider;

    @Transactional
    public UserResponseDto.RegisterDto signUp(UserRequestDto.RegisterDto registerDto) {
        if (userRepository.findByLoginId(registerDto.getLoginId()).isPresent()) {
            throw new DuplicateUserException("이미 존재하는 아이디입니다.");
        }

        User user = User.builder()
                .loginId(registerDto.getLoginId())
                .password(passwordEncoder.encode(registerDto.getPassword())) // 비밀번호 암호화
                .hint(registerDto.getHint())
                .role(Role.ADMIN) // 관리자 역할 부여
                .build();

        User savedUser = userRepository.save(user);
        return new UserResponseDto.RegisterDto(savedUser);
    }

    @Transactional
    public SignInResultDto signIn(UserRequestDto.LoginDto loginDto) {
        User user = userRepository.findByLoginId(loginDto.getLoginId())
                .orElseThrow(() -> new UserNotFoundException("존재하지 않는 아이디입니다."));

        // 비밀번호 비교
        if (!passwordEncoder.matches(loginDto.getPassword(), user.getPassword())) {
            throw new PasswordNotMatchException("비밀번호가 일치하지 않습니다.");
        }

        // 관리자만 로그인 허용
        if (user.getRole() != Role.ADMIN) {
            throw new PasswordNotMatchException("관리자 계정만 로그인할 수 있습니다.");
        }

        // 로그인 성공 시 JWT 토큰 생성
        String accessToken = jwtTokenProvider.createAccessToken(user.getLoginId());
        String refreshToken = jwtTokenProvider.createRefreshToken();

        return new SignInResultDto(true, 0, "로그인 성공", new SignInResultDto.TokenInfo(accessToken, refreshToken));
    }

    @Transactional
    public void resetPassword(UserRequestDto.ResetPasswordDto resetPasswordDto) {
        User user = userRepository.findByLoginId(resetPasswordDto.getLoginId())
                .orElseThrow(() -> new UserNotFoundException("존재하지 않는 아이디입니다."));

        // 힌트 비교
        if (!user.getHint().equals(resetPasswordDto.getHint())) {
            throw new PasswordNotMatchException("비밀번호 힌트가 일치하지 않습니다.");
        }

        // 새로운 비밀번호 암호화 후 업데이트
        user.updatePassword(passwordEncoder.encode(resetPasswordDto.getNewPassword()));
        userRepository.save(user); // 변경된 비밀번호 저장
    }
}