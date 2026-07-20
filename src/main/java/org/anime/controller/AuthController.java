package org.anime.controller;

import jakarta.validation.Valid;
import org.anime.config.JwtTokenProvider;
import org.anime.dto.request.LoginRequest;
import org.anime.dto.request.RegisterRequest;
import org.anime.dto.request.TokenRefreshRequest;
import org.anime.dto.response.JwtResponse;
import org.anime.entity.Role;
import org.anime.entity.Status;
import org.anime.entity.User;
import org.anime.entity.RefreshToken;
import org.anime.repository.UserRepository;
import org.anime.service.RefreshTokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtTokenProvider tokenProvider;

    @Autowired
    private RefreshTokenService refreshTokenService;

    @PostMapping("/login")
    public ResponseEntity<?> authenticateUser(@Valid @RequestBody LoginRequest loginRequest) {
        try {
            // Đối chiếu thông tin đăng nhập từ AuthenticationManager
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(loginRequest.getUsername(), loginRequest.getPassword())
            );

            SecurityContextHolder.getContext().setAuthentication(authentication);

            // Sinh Access Token (Ngắn hạn)
            String jwt = tokenProvider.generateToken(authentication);

            String currentUsername = authentication.getName();
            User user = userRepository.findByUsername(currentUsername).get();

            // Sinh Refresh Token (Dài hạn) lưu xuống DB
            RefreshToken refreshToken = refreshTokenService.createRefreshToken(user.getId());

            // Trả về HTTP 200 OK kèm bộ đôi Token hoàn chỉnh
            return ResponseEntity.ok(new JwtResponse(
                    jwt,
                    "Bearer",
                    refreshToken.getToken(),
                    user.getId(),
                    user.getUsername(),
                    user.getEmail(),
                    user.getRole().name()
            ));

        } catch (BadCredentialsException e) {
            // Luồng ngoại lệ: Sai thông tin đăng nhập -> Trả về HTTP 401 Unauthorized
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "Tài khoản hoặc mật khẩu không chính xác!"));
        } catch (LockedException | DisabledException e) {
            // Luồng ngoại lệ: Tài khoản bị khóa -> Trả về HTTP 403 Forbidden
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(Map.of("message", e.getMessage()));
        }
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@Valid @RequestBody RegisterRequest signUpRequest) {
        if (userRepository.existsByUsername(signUpRequest.getUsername())) {
            return ResponseEntity.badRequest().body(Map.of("message", "Lỗi: Tên đăng nhập đã tồn tại!"));
        }

        if (userRepository.existsByEmail(signUpRequest.getEmail())) {
            return ResponseEntity.badRequest().body(Map.of("message", "Lỗi: Email đã được sử dụng!"));
        }

        User user = User.builder()
                .username(signUpRequest.getUsername())
                .email(signUpRequest.getEmail())
                .password(passwordEncoder.encode(signUpRequest.getPassword()))
                .fullName(signUpRequest.getFullName())
                .role(Role.USER)
                .status(Status.ACTIVE)
                .build();

        userRepository.save(user);
        return ResponseEntity.ok(Map.of("message", "Đăng ký tài khoản thành công!"));
    }

    @PostMapping("/refreshtoken")
    public ResponseEntity<?> refreshToken(@Valid @RequestBody TokenRefreshRequest request) {
        String requestRefreshToken = request.getRefreshToken();

        return refreshTokenService.findByToken(requestRefreshToken)
                .map(refreshTokenService::verifyExpiration)
                .map(RefreshToken::getUser)
                .map(user -> {
                    String token = tokenProvider.generateTokenFromUsername(user.getUsername());
                    return ResponseEntity.ok(Map.of(
                            "accessToken", token,
                            "refreshToken", requestRefreshToken,
                            "type", "Bearer"
                    ));
                })
                .orElseThrow(() -> new RuntimeException("Lỗi: Refresh token không hợp lệ!"));
    }

    @PostMapping("/logout")
    public ResponseEntity<?> logoutUser() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication != null && !"anonymousUser".equals(authentication.getName())) {
            String currentUsername = authentication.getName();
            User user = userRepository.findByUsername(currentUsername).get();

            // Đăng xuất: Xóa Refresh Token trong DB để vô hiệu hóa chu kỳ đổi token mới
            refreshTokenService.deleteByUserId(user.getId());
            SecurityContextHolder.clearContext();

            return ResponseEntity.ok(Map.of("message", "Đăng xuất và thu hồi Token thành công!"));
        }
        return ResponseEntity.badRequest().body(Map.of("message", "Yêu cầu đăng xuất không hợp lệ!"));
    }
}