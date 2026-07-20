package org.anime.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    // API Test dành riêng cho Admin
    @GetMapping("/dashboard")
    public ResponseEntity<?> getAdminDashboard() {
        return ResponseEntity.ok(Map.of(
                "status", "Thành công",
                "message", "Chào mừng Sếp! Dữ liệu Dashboard bảo mật của Admin đã được tải."
        ));
    }
}