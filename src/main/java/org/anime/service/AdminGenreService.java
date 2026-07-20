package org.anime.service;

import org.anime.dto.request.GenreRequest;
import org.anime.entity.Genre;
import java.util.List;

public interface AdminGenreService {
    Genre createGenre(GenreRequest request);
    List<Genre> getAllGenres(); // Thêm hàm này để sau này xem danh sách luôn
    Genre updateGenre(Long id, GenreRequest request); // Hàm sửa
    void deleteGenre(Long id);                        // Hàm xóa
}