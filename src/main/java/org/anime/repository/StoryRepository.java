package org.anime.repository;

import org.anime.entity.Story;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface StoryRepository extends JpaRepository<Story, Long> {

    // 1. Tìm kiếm truyện theo tên (Giữ nguyên cũ)
    List<Story> findByTitleContainingIgnoreCase(String title);

    // 2. Lấy top 5 truyện có lượt xem cao nhất (Giữ nguyên cũ)
    List<Story> findTop5ByOrderByViewCountDesc();

    // 🔥 3. THÊM MỚI: API tìm kiếm nâng cao kết hợp Phân trang + Tìm kiếm theo tên + Lọc theo Thể loại (Genre)
    @Query("SELECT s FROM Story s LEFT JOIN s.genres g " +
            "WHERE (:keyword IS NULL OR LOWER(s.title) LIKE LOWER(CONCAT('%', :keyword, '%'))) " +
            "AND (:genreId IS NULL OR g.id = :genreId)")
    Page<Story> searchStoriesAdvanced(
            @Param("keyword") String keyword,
            @Param("genreId") Long genreId,
            Pageable pageable
    );
}