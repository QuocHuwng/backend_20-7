package org.anime.repository;

import org.anime.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CommentRepository extends JpaRepository<Comment, Long> {
    // Lấy danh sách bình luận của một bộ truyện, xếp từ mới nhất đến cũ nhất
    List<Comment> findByStoryIdOrderByCreatedAtDesc(Long storyId);
}