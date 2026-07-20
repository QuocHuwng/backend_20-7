package org.anime.controller;

import org.anime.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/admin/comments") // Đường dẫn gốc: /api/admin/comments
public class AdminCommentController {

    @Autowired
    private AdminService adminService;

    // API Admin xóa bình luận vi phạm
    // 🔥 SỬA TẠI ĐÂY: Chỉ để lại /{commentId} thay vì /comments/{commentId}
    @DeleteMapping("/{commentId}")
    public ResponseEntity<?> deleteComment(@PathVariable Long commentId) {
        adminService.deleteCommentByAdmin(commentId);
        return ResponseEntity.ok(Map.of("message", "Đã xóa bình luận vi phạm thành công!"));
    }
    // API lấy dữ liệu thống kê Dashboard cho Admin
    // GET /api/admin/comments/dashboard/stats
    @GetMapping("/dashboard/stats")
    public ResponseEntity<?> getDashboardStats() {
        org.anime.dto.DashboardStatsDTO stats = adminService.getDashboardStats();
        return ResponseEntity.ok(stats);
    }
}