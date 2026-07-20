package org.anime.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.io.Serializable;
import java.time.LocalDateTime;

@Entity
@Table(name = "favorites")
@Data
// Thêm IdClass để JPA hiểu đây là bảng trung gian dùng khóa phức hợp
@IdClass(FavoriteId.class)
public class Favorite {

    @Id // Khóa chính 1
    @ManyToOne
    @JoinColumn(name = "user_id")
    private User user;

    @Id // Khóa chính 2
    @ManyToOne
    @JoinColumn(name = "story_id")
    private Story story;

    private LocalDateTime createdAt;
}

// 🔥 TẠO THÊM CLASS PHỤ NÀY NGAY BÊN DƯỚI (Hoặc tạo file FavoriteId.java riêng cùng thư mục)
// Mục đích để định nghĩa kiểu dữ liệu cho khóa phức hợp
class FavoriteId implements Serializable {
    private Long user;  // Tên phải trùng với tên thuộc tính 'user' ở trên
    private Long story; // Tên phải trùng với tên thuộc tính 'story' ở trên

    // Cần có constructor trống, equals và hashCode (Lombok @Data sẽ tự lo nếu viết class riêng, hoặc viết chay)
    public FavoriteId() {}
    public FavoriteId(Long user, Long story) {
        this.user = user;
        this.story = story;
    }
}