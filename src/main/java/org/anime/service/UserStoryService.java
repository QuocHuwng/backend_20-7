package org.anime.service;

import org.anime.entity.Genre;
import org.anime.entity.Story;
import java.util.List;
import org.springframework.data.domain.Page;
public interface UserStoryService {
    List<Story> getAllStoriesForUser(); // Xem toàn bộ truyện
    List<Genre> getAllGenresForUser();   // Xem toàn bộ thể loại để chọn
    List<Story> searchStories(String keyword); // Tìm kiếm truyện
    Story getStoryDetailForUser(Long storyId); // Xem chi tiết truyện theo ID
    org.anime.entity.Chapter getChapterDetailForUser(Long chapterId); // Xem nội dung chương để đọc
    org.anime.entity.Comment addComment(Long storyId, String username, String content);
    List<org.anime.entity.Comment> getCommentsByStory(Long storyId);
    String toggleFavorite(Long storyId, String username);
    List<org.anime.entity.Story> getUserFavorites(String username);
    void saveOrUpdateHistory(String username, Long chapterId); // Tự động lưu lịch sử khi đọc
    List<org.anime.entity.ReadingHistory> getUserHistory(String username); // Lấy danh sách lịch sử để hiển thị
    Page<org.anime.entity.Story> getStoriesWithPagination(String keyword, Long genreId, int page, int size);
    void deleteComment(Long commentId, String username);
}