package org.anime.repository;

import org.anime.entity.Chapter;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ChapterRepository extends JpaRepository<Chapter, Long> {
    // Lấy toàn bộ danh sách chương của 1 bộ truyện sắp xếp theo số chương tăng dần
    List<Chapter> findByStoryIdOrderByChapterNumberAsc(Long storyId);

    // Tìm chính xác một chương cụ thể để đọc
    Optional<Chapter> findByStoryIdAndChapterNumber(Long storyId, Integer chapterNumber);
    // 🔥 THÊM DÒNG NÀY: Xóa tất cả chương dựa vào ID truyện
    void deleteByStoryId(Long storyId);
    List<Chapter> findByStoryId(Long storyId);
}