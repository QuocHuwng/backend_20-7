package org.anime.dto.request;

import lombok.Getter;
import lombok.Setter;
import java.util.Set;

@Getter
@Setter
public class StoryRequest {
    private String title;
    private String author;
    private String coverImage;
    private String summary;
    private String status; // Gửi lên: "ONGOING" hoặc "COMPLETED"
    private Set<Long> genreIds; // Danh sách ID thể loại (Ví dụ: [1, 2, 3] tương ứng Isekai, Harem...)
}