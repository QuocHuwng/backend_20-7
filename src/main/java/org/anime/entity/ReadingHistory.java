package org.anime.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "reading_history")
@Data
@IdClass(ReadingHistoryId.class) // Định nghĩa khóa phức hợp
public class ReadingHistory {

    @Id
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @Id
    @ManyToOne
    @JoinColumn(name = "story_id")
    private Story story;

    @ManyToOne
    @JoinColumn(name = "chapter_id")
    private Chapter chapter;

    private LocalDateTime readAt;
}

// Class định nghĩa khóa phức hợp cho lịch sử đọc
class ReadingHistoryId implements Serializable {
    private Long user;
    private Long story;

    public ReadingHistoryId() {}
    public ReadingHistoryId(Long user, Long story) {
        this.user = user;
        this.story = story;
    }
}