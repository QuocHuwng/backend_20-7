package org.anime.dto;

import lombok.Data;
import org.anime.entity.Story;
import java.util.List;

@Data
public class DashboardStatsDTO {
    private long totalUsers;
    private long totalStories;
    private long totalComments;
    private List<Story> topViewedStories;
}