package org.anime.repository;

import org.anime.entity.ReadingHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

public interface ReadingHistoryRepository extends JpaRepository<ReadingHistory, Long> {

    // 🔥 Fix lỗi hàm tìm kiếm theo User và Story
    @Query("SELECT rh FROM ReadingHistory rh WHERE rh.user.id = :userId AND rh.story.id = :storyId")
    Optional<ReadingHistory> findByUserIdAndStoryId(@Param("userId") Long userId, @Param("storyId") Long storyId);

    // 🔥 Fix lỗi hàm lấy danh sách lịch sử đọc của User
    @Query("SELECT rh FROM ReadingHistory rh WHERE rh.user.id = :userId ORDER BY rh.readAt DESC")
    List<ReadingHistory> findByUserIdOrderByReadAtDesc(@Param("userId") Long userId);
}