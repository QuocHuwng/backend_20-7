package org.anime.controller;

import org.anime.service.impl.AdminUserServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/admin/users")
public class AdminUserController {

    @Autowired
    private AdminUserServiceImpl adminUserService;

    // API Khóa hoặc mở khóa tài khoản
    // Ví dụ: PUT /api/admin/users/5/status?status=LOCKED
    @PutMapping("/{id}/status")
    public ResponseEntity<?> changeUserStatus(@PathVariable Long id, @RequestParam String status) {
        adminUserService.toggleUserStatus(id, status);
        return ResponseEntity.ok(Map.of(
                "message", "Cập nhật trạng thái người dùng thành công sang: " + status
        ));
    }
}