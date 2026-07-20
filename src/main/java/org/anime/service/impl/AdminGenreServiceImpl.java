package org.anime.service.impl;
import org.anime.repository.GenreRepository; // Thay đổi package cho đúng với thư mục repository của ông
import org.anime.dto.request.GenreRequest;
import org.anime.entity.Genre;
import org.anime.repository.GenreRepository; // Đảm bảo ông đã có GenreRepository nhé
import org.anime.service.AdminGenreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminGenreServiceImpl implements AdminGenreService {

    @Autowired
    private GenreRepository genreRepository;

    @Override
    public Genre createGenre(GenreRequest request) {
        // Kiểm tra xem tên thể loại đã tồn tại chưa
        if (genreRepository.existsByName(request.getName())) {
            throw new RuntimeException("Thể loại này đã tồn tại trong hệ thống!");
        }

        Genre genre = new Genre();
        genre.setName(request.getName());
        genre.setDescription(request.getDescription());

        return genreRepository.save(genre);
    }

    @Override
    public List<Genre> getAllGenres() {
        return genreRepository.findAll();
    }
    @Override
    @org.springframework.transaction.annotation.Transactional
    public Genre updateGenre(Long id, GenreRequest request) {
        // 1. Tìm thể loại cần sửa, không thấy thì ném lỗi
        Genre genre = genreRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy thể loại có ID: " + id));

        // 2. Nếu Admin đổi sang tên mới, phải check xem tên mới đó có bị trùng với thể loại khác không
        if (!genre.getName().equals(request.getName()) && genreRepository.existsByName(request.getName())) {
            throw new RuntimeException("Tên thể loại này đã tồn tại trong hệ thống!");
        }

        // 3. Cập nhật dữ liệu mới
        genre.setName(request.getName());
        genre.setDescription(request.getDescription());

        return genreRepository.save(genre);
    }

    @Override
    @org.springframework.transaction.annotation.Transactional
    public void deleteGenre(Long id) {
        // 1. Check xem thể loại có tồn tại không
        Genre genre = genreRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy thể loại có ID: " + id));

        // 2. Tiến hành xóa (Lưu ý: Do trong file SQL bảng trung gian story_genre có ON DELETE CASCADE
        // nên khi xóa thể loại, các liên kết truyện-thể loại liên quan sẽ tự động bị xóa theo)
        genreRepository.delete(genre);
    }
}