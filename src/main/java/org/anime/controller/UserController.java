package org.anime.controller;

import org.anime.service.UserStoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/user")
public class UserController {

    @Autowired
    private UserStoryService userStoryService;

    // Hàm phụ trợ để lấy nhanh username từ Security Context (Token JWT)
    private String getCurrentUsername() {
        return SecurityContextHolder.getContext().getAuthentication().getName();
    }

    // 1. API Đăng bình luận
    @PostMapping("/stories/{storyId}/comment")
    public ResponseEntity<?> addComment(@PathVariable Long storyId, @RequestBody Map<String, String> body) {
        String content = body.get("content");
        var comment = userStoryService.addComment(storyId, getCurrentUsername(), content);
        return ResponseEntity.ok(comment);
    }

    // 2. API Thêm/Xóa yêu thích (Toggle)
    @PostMapping("/stories/{storyId}/favorite")
    public ResponseEntity<?> toggleFavorite(@PathVariable Long storyId) {
        String message = userStoryService.toggleFavorite(storyId, getCurrentUsername());
        return ResponseEntity.ok(Map.of("message", message));
    }

    // 3. API Xem danh sách truyện đã lưu của cá nhân
    @GetMapping("/favorites")
    public ResponseEntity<?> getMyFavorites() {
        var list = userStoryService.getUserFavorites(getCurrentUsername());
        return ResponseEntity.ok(list);
    }

    // 4. API Lấy danh sách lịch sử đọc của User
    @GetMapping("/history")
    public ResponseEntity<?> getMyReadingHistory() {
        var historyList = userStoryService.getUserHistory(getCurrentUsername());
        return ResponseEntity.ok(historyList);
    }

    // ==================== API BÌNH LUẬN MỚI ====================

    @GetMapping("/stories/{storyId}/comments")
    public ResponseEntity<?> getComments(@PathVariable Long storyId) {
        return ResponseEntity.ok(userStoryService.getCommentsByStory(storyId));
    }

    @DeleteMapping("/comments/{commentId}")
    public ResponseEntity<?> deleteComment(@PathVariable Long commentId) {
        userStoryService.deleteComment(commentId, getCurrentUsername());
        return ResponseEntity.ok().build();
    }
}