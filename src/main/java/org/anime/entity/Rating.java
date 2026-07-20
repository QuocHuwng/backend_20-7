package org.anime.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "ratings")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@IdClass(RatingId.class)
public class Rating {

    @Id
    @Column(name = "user_id")
    private Long userId;

    @Id
    @Column(name = "story_id")
    private Long storyId;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("userId")
    @JoinColumn(name = "user_id", insertable = false, updatable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("storyId")
    @JoinColumn(name = "story_id", insertable = false, updatable = false)
    private Story story;

    @Column(name = "rating_value", nullable = false)
    private Integer ratingValue;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
}

// Class phụ định nghĩa khóa chính phức hợp nằm chung file
@Data
@NoArgsConstructor
@AllArgsConstructor
class RatingId implements java.io.Serializable {
    private Long userId;
    private Long storyId;
}