package org.anime.controller;

import org.anime.dto.request.StoryRequest;
import org.anime.dto.request.ChapterRequest;
import org.anime.entity.Chapter;
import org.anime.entity.Story;
import org.anime.service.AdminStoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin/stories")
public class AdminStoryController {

    @Autowired
    private AdminStoryService adminStoryService;

    // ===========================
    // STORY
    // ===========================

    @GetMapping
    public ResponseEntity<?> getAllStories() {
        try {
            List<Story> stories = adminStoryService.getAllStories();
            return ResponseEntity.ok(stories);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Lỗi hệ thống khi lấy danh sách truyện: " + e.getMessage());
        }
    }

    @PostMapping
    public ResponseEntity<?> createStory(@RequestBody StoryRequest storyRequest) {
        Story savedStory = adminStoryService.createStory(storyRequest);
        return ResponseEntity.ok(Map.of(
                "message", "Thêm bộ truyện mới thành công!",
                "storyId", savedStory.getId(),
                "title", savedStory.getTitle()
        ));
    }

    @PutMapping("/{storyId}")
    public ResponseEntity<?> updateStory(@PathVariable Long storyId,
                                         @RequestBody StoryRequest storyRequest) {

        Story updatedStory = adminStoryService.updateStory(storyId, storyRequest);

        return ResponseEntity.ok(Map.of(
                "message", "Cập nhật bộ truyện thành công!",
                "storyId", updatedStory.getId()
        ));
    }

    @DeleteMapping("/{storyId}")
    public ResponseEntity<?> deleteStory(@PathVariable Long storyId) {
        adminStoryService.deleteStory(storyId);

        return ResponseEntity.ok(Map.of(
                "message", "Xóa bộ truyện và toàn bộ chương thành công!"
        ));
    }

    // ===========================
    // CHAPTER
    // ===========================

    @GetMapping("/{storyId}/chapters")
    public ResponseEntity<List<Chapter>> getChaptersByStoryId(@PathVariable Long storyId) {
        return ResponseEntity.ok(adminStoryService.getChaptersByStoryId(storyId));
    }

    @PostMapping("/{storyId}/chapters")
    public ResponseEntity<?> createChapter(@PathVariable Long storyId,
                                           @RequestBody ChapterRequest chapterRequest) {

        Chapter savedChapter = adminStoryService.createChapter(storyId, chapterRequest);

        return ResponseEntity.ok(Map.of(
                "message", "Đăng chương mới thành công!",
                "chapterId", savedChapter.getId(),
                "chapterNumber", savedChapter.getChapterNumber(),
                "chapterTitle", savedChapter.getTitle()
        ));
    }

    @PutMapping("/chapters/{chapterId}")
    public ResponseEntity<?> updateChapter(@PathVariable Long chapterId,
                                           @RequestBody ChapterRequest chapterRequest) {

        Chapter updatedChapter = adminStoryService.updateChapter(chapterId, chapterRequest);

        return ResponseEntity.ok(Map.of(
                "message", "Cập nhật chương thành công!",
                "chapterId", updatedChapter.getId(),
                "chapterNumber", updatedChapter.getChapterNumber()
        ));
    }

    @DeleteMapping("/chapters/{chapterId}")
    public ResponseEntity<?> deleteChapter(@PathVariable Long chapterId) {

        adminStoryService.deleteChapter(chapterId);

        return ResponseEntity.ok(Map.of(
                "message", "Xóa chương thành công!"
        ));
    }
}