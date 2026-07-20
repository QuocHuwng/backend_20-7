package org.anime.service;

import org.anime.dto.request.StoryRequest;
import org.anime.dto.request.ChapterRequest;
import org.anime.entity.Chapter;
import org.anime.entity.Story;

import java.util.List; // Nhớ import thư viện List này nhé ông

public interface AdminStoryService {
    // Thêm bộ truyện mới
    Story createStory(StoryRequest request);

    // Sửa thông tin truyện
    Story updateStory(Long storyId, StoryRequest request);

    // Xóa truyện (Xóa truyện sẽ tự động xóa sạch các chương của truyện đó nhờ CascadeType.ALL)
    void deleteStory(Long storyId);

    // 🎯 Thêm mới: Lấy danh sách chương của một bộ truyện theo ID truyện
    List<Chapter> getChaptersByStoryId(Long storyId);

    // Đăng chương mới cho truyện
    Chapter createChapter(Long storyId, ChapterRequest request);

    // Sửa nội dung một chương
    Chapter updateChapter(Long chapterId, ChapterRequest request);

    // Xóa một chương
    void deleteChapter(Long chapterId);
    List<Story> getAllStories();
    Story getStoryById(Long storyId);

    Chapter getChapterById(Long chapterId);

}