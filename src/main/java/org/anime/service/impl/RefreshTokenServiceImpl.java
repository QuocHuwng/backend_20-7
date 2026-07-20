package org.anime.service.impl;

import org.anime.entity.RefreshToken;
import org.anime.repository.RefreshTokenRepository;
import org.anime.repository.UserRepository;
import org.anime.service.RefreshTokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.Instant;
import java.util.Optional;
import java.util.UUID;

@Service
public class RefreshTokenServiceImpl implements RefreshTokenService {

    private final Long refreshTokenDurationMs = 86400000L; // 24 tiếng

    @Autowired
    private RefreshTokenRepository refreshTokenRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public Optional<RefreshToken> findByToken(String token) {
        return refreshTokenRepository.findByToken(token);
    }

    @Override
    @Transactional
    public RefreshToken createRefreshToken(Long userId) {
        var user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy User với ID: " + userId));

        // CHUẨN HÓA LOGIC: Dùng findByUser(user) để check chuẩn xác trạng thái DB thật
        return refreshTokenRepository.findByUser(user)
                .map(existingToken -> {
                    // NẾU ĐÃ CÓ: Chỉ cập nhật (Hibernate tự động sinh câu lệnh UPDATE)
                    existingToken.setToken(UUID.randomUUID().toString());
                    existingToken.setExpiryDate(Instant.now().plusMillis(refreshTokenDurationMs));
                    return refreshTokenRepository.save(existingToken);
                })
                .orElseGet(() -> {
                    // NẾU CHƯA CÓ: Tạo mới (Hibernate tự động sinh câu lệnh INSERT)
                    RefreshToken newRefreshToken = RefreshToken.builder()
                            .user(user)
                            .token(UUID.randomUUID().toString())
                            .expiryDate(Instant.now().plusMillis(refreshTokenDurationMs))
                            .build();
                    return refreshTokenRepository.save(newRefreshToken);
                });
    }

    @Override
    public RefreshToken verifyExpiration(RefreshToken token) {
        if (token.getExpiryDate().compareTo(Instant.now()) < 0) {
            refreshTokenRepository.delete(token);
            throw new RuntimeException("Refresh token đã hết hạn. Vui lòng đăng nhập lại!");
        }
        return token;
    }

    @Override
    @Transactional
    public int deleteByUserId(Long userId) {
        var user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy User với ID: " + userId));
        return refreshTokenRepository.deleteByUser(user);
    }
}