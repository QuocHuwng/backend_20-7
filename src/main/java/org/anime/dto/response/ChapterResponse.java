package org.anime.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class ChapterResponse {

    private Long id;
    private Integer chapterNumber;
    private String title;
    private String content;
}