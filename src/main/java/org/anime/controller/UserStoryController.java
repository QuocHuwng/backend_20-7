package org.anime.controller;

import org.anime.entity.Genre;
import org.anime.entity.Story;
import org.anime.service.UserStoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/public")
public class UserStoryController {

    @Autowired
    private UserStoryService userStoryService;

    // 1. API lấy toàn bộ truyện ra trang chủ
    @GetMapping("/stories")
    public ResponseEntity<List<Story>> getAllStories() {
        List<Story> stories = userStoryService.getAllStoriesForUser();
        return ResponseEntity.ok(stories);
    }

    // 2. API lấy danh sách thể loại cho User chọn
    @GetMapping("/genres")
    public ResponseEntity<List<Genre>> getAllGenres() {
        List<Genre> genres = userStoryService.getAllGenresForUser();
        return ResponseEntity.ok(genres);
    }

    // 3. API Tìm kiếm truyện theo từ khóa
    // Ví dụ: GET /api/public/stories/search?keyword=tien hiep
    @GetMapping("/stories/search")
    public ResponseEntity<List<Story>> searchStories(@RequestParam String keyword) {
        List<Story> results = userStoryService.searchStories(keyword);
        return ResponseEntity.ok(results);
    }
    // 4. API Xem chi tiết một bộ truyện (Bao gồm cả danh sách chương bên trong)
    // Ví dụ: GET /api/public/stories/4
    @GetMapping("/stories/{id}")
    public ResponseEntity<Story> getStoryDetail(@PathVariable Long id) {
        Story story = userStoryService.getStoryDetailForUser(id);
        return ResponseEntity.ok(story);
    }
    // 5. API Đọc nội dung chi tiết của một chương truyện
    // Ví dụ: GET /api/public/chapters/12
    @GetMapping("/chapters/{chapterId}")
    public ResponseEntity<?> getChapterDetail(@PathVariable Long chapterId) {
        var chapter = userStoryService.getChapterDetailForUser(chapterId);

        // 🔥 TỰ ĐỘNG LƯU LỊCH SỬ NẾU USER ĐÃ ĐĂNG NHẬP
        var auth = org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated() && !auth.getPrincipal().equals("anonymousUser")) {
            userStoryService.saveOrUpdateHistory(auth.getName(), chapterId);
        }

        return ResponseEntity.ok(chapter);
    }

}