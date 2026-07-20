package org.anime.service.impl;

import org.anime.dto.DashboardStatsDTO;
import org.anime.repository.CommentRepository;
import org.anime.repository.StoryRepository; // Đã thêm import
import org.anime.repository.UserRepository;  // Đã thêm import
import org.anime.service.AdminService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminCommentServiceImpl implements AdminService {

    @Autowired
    private CommentRepository commentRepository;

    @Autowired
    private UserRepository userRepository; // 🔥 Đã thêm inject UserRepository

    @Autowired
    private StoryRepository storyRepository; // 🔥 Đã thêm inject StoryRepository

    @Override
    public void deleteCommentByAdmin(Long commentId) {
        var comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy bình luận có ID: " + commentId));

        commentRepository.delete(comment);
    }

    // 🔥 2. THÊM MỚI: Hàm lấy dữ liệu Dashboard thống kê
    @Override
    public DashboardStatsDTO getDashboardStats() {
        DashboardStatsDTO stats = new DashboardStatsDTO();

        // Đếm tổng số lượng trên hệ thống - Đã hết báo đỏ
        stats.setTotalUsers(userRepository.count());
        stats.setTotalStories(storyRepository.count());
        stats.setTotalComments(commentRepository.count());

        // Lấy top 5 truyện xem nhiều từ hàm có sẵn trong repository của ông - Đã hết báo đỏ
        stats.setTopViewedStories(storyRepository.findTop5ByOrderByViewCountDesc());

        return stats;
    }
}