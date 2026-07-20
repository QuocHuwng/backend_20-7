package org.anime.controller;

import org.anime.repository.StoryRepository;
import org.anime.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/admin/dashboard")
public class AdminDashboardController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private StoryRepository storyRepository;

    @GetMapping("/stats")
    public ResponseEntity<?> getSystemStats() {
        long totalUsers = userRepository.count();     // Đếm tổng số user trong DB
        long totalStories = storyRepository.count(); // Đếm tổng số truyện đang có

        // Lấy danh sách top 5 truyện đọc nhiều nhất
        var topStories = storyRepository.findTop5ByOrderByViewCountDesc();

        return ResponseEntity.ok(Map.of(
                "totalUsers", totalUsers,
                "totalStories", totalStories,
                "topViewedStories", topStories
        ));
    }
}