package org.anime.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ChapterRequest {
    private Integer chapterNumber;
    private String title;
    private String content; // Nội dung truyện chữ LONGTEXT
}