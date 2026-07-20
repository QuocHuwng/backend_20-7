package org.anime.service.impl;

import org.anime.entity.User;
import org.anime.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AdminUserServiceImpl {

    @Autowired
    private UserRepository userRepository;

    @Transactional
    public void toggleUserStatus(Long userId, String statusStr) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy người dùng có ID: " + userId));

        try {
            org.anime.entity.Status statusEnum = org.anime.entity.Status.valueOf(statusStr.toUpperCase());

            user.setStatus(statusEnum); // Đổi trạng thái trực tiếp bằng Enum
            userRepository.save(user);
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Trạng thái truyền vào không hợp lệ! Chỉ chấp nhận ACTIVE hoặc LOCKED.");
        }
    }
}