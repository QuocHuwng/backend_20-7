package org.anime.repository;

import org.anime.entity.Favorite;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

public interface FavoriteRepository extends JpaRepository<Favorite, Long> {

    // 🔥 Dùng @Query để tự định nghĩa câu lệnh tìm kiếm theo User ID và Story ID không phụ thuộc vào cột id độc lập
    @Query("SELECT f FROM Favorite f WHERE f.user.id = :userId AND f.story.id = :storyId")
    Optional<Favorite> findByUserIdAndStoryId(@Param("userId") Long userId, @Param("storyId") Long storyId);

    @Query("SELECT f FROM Favorite f WHERE f.user.id = :userId")
    List<Favorite> findByUserId(@Param("userId") Long userId);
}