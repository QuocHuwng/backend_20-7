package org.anime.controller;

import org.anime.dto.request.GenreRequest;
import org.anime.entity.Genre;
import org.anime.service.AdminGenreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/admin/genres")
public class AdminGenreController {

    @Autowired
    private AdminGenreService adminGenreService;

    // 1. API Xem toàn bộ thể loại (Đã sửa biến chuẩn và xóa hàm trùng lặp)
    @GetMapping
    public ResponseEntity<?> getAllGenres() {
        try {
            List<Genre> genres = adminGenreService.getAllGenres();
            return ResponseEntity.ok(genres);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Lỗi hệ thống khi lấy danh mục thể loại: " + e.getMessage());
        }
    }

    // 2. API Thêm mới thể loại
    @PostMapping
    public ResponseEntity<?> createGenre(@RequestBody GenreRequest genreRequest) {
        Genre genre = adminGenreService.createGenre(genreRequest);
        return ResponseEntity.ok(Map.of(
                "message", "Thêm thể loại mới thành công!",
                "genreId", genre.getId(),
                "name", genre.getName()
        ));
    }

    // 3. API Chỉnh sửa thể loại theo ID
    @PutMapping("/{id}")
    public ResponseEntity<?> updateGenre(@PathVariable Long id, @RequestBody GenreRequest genreRequest) {
        Genre updatedGenre = adminGenreService.updateGenre(id, genreRequest);
        return ResponseEntity.ok(Map.of(
                "message", "Cập nhật thể loại thành công!",
                "genreId", updatedGenre.getId(),
                "name", updatedGenre.getName()
        ));
    }

    // 4. API Xóa thể loại theo ID
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteGenre(@PathVariable Long id) {
        adminGenreService.deleteGenre(id);
        return ResponseEntity.ok(Map.of(
                "message", "Xóa thể loại thành công!"
        ));
    }
}