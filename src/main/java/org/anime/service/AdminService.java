package org.anime.service;

import org.anime.dto.DashboardStatsDTO;

public interface AdminService {
    void deleteCommentByAdmin(Long commentId); // Admin xóa bình luận vi phạm
    DashboardStatsDTO getDashboardStats(); // Thêm dòng này vào nha ông
}