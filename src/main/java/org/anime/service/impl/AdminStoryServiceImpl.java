package org.anime.service.impl;

import org.anime.dto.request.StoryRequest;
import org.anime.dto.request.ChapterRequest;
import org.anime.entity.Chapter;
import org.anime.entity.Genre;
import org.anime.entity.Story;
import org.anime.repository.ChapterRepository;
import org.anime.repository.GenreRepository;
import org.anime.repository.StoryRepository;
import org.anime.service.AdminStoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class AdminStoryServiceImpl implements AdminStoryService {

    @Autowired
    private StoryRepository storyRepository;

    @Autowired
    private ChapterRepository chapterRepository;

    // Giả định ông bổ sung nhanh file interface GenreRepository extends JpaRepository<Genre, Long>
    @Autowired
    private GenreRepository genreRepository;

    @Override
    @Transactional
    public Story createStory(StoryRequest request) {
        // Lấy danh sách thể loại từ DB dựa vào danh sách ID truyền lên
        Set<Genre> genres = new HashSet<>();
        if (request.getGenreIds() != null && !request.getGenreIds().isEmpty()) {
            genres.addAll(genreRepository.findAllById(request.getGenreIds()));
        }

        Story story = new Story();
        story.setTitle(request.getTitle());
        story.setAuthor(request.getAuthor() != null ? request.getAuthor() : "Khuyết Danh");
        story.setCoverImage(request.getCoverImage());
        story.setSummary(request.getSummary());
        if (request.getStatus() != null) {
            story.setStatus(request.getStatus());
        }
        story.setViewCount(0); // Mặc định truyện mới tạo có 0 lượt xem
        story.setGenres(genres);

        return storyRepository.save(story);
    }

    @Override
    @Transactional
    public Chapter createChapter(Long storyId, ChapterRequest request) {
        // 1. Kiểm tra xem bộ truyện có tồn tại không
        Story story = storyRepository.findById(storyId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy bộ truyện với ID: " + storyId));

        // 2. Tạo chương mới gán cho bộ truyện đó
        Chapter chapter = new Chapter();
        chapter.setStory(story);
        chapter.setChapterNumber(request.getChapterNumber());
        chapter.setTitle(request.getTitle());
        chapter.setContent(request.getContent());

        return chapterRepository.save(chapter);
    }
    @Override
    @Transactional
    public Story updateStory(Long storyId, StoryRequest request) {
        Story story = storyRepository.findById(storyId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy bộ truyện với ID: " + storyId));

        story.setTitle(request.getTitle());
        story.setAuthor(request.getAuthor() != null ? request.getAuthor() : "Khuyết Danh");
        story.setCoverImage(request.getCoverImage());
        story.setSummary(request.getSummary());
        story.setStatus(request.getStatus());

        // Cập nhật lại danh sách thể loại nếu có gửi lên
        if (request.getGenreIds() != null) {
            Set<Genre> updatedGenres = new HashSet<>(genreRepository.findAllById(request.getGenreIds()));
            story.setGenres(updatedGenres);
        }

        return storyRepository.save(story);
    }

    @Override
    @Transactional
    public void deleteStory(Long storyId) {
        if (!storyRepository.existsById(storyId)) {
            throw new RuntimeException("Không tìm thấy bộ truyện với ID: " + storyId);
        }

        // 1. Gọi xuống ChapterRepository để dọn sạch tất cả chương của truyện này trước
        chapterRepository.deleteByStoryId(storyId);

        // 2. Sau khi các chương con đã bay màu, tiến hành xóa truyện gốc
        storyRepository.deleteById(storyId);
    }

    @Override
    public List<Chapter> getChaptersByStoryId(Long storyId) {
        // Gọi xuống JpaRepository của Chương để tìm tất cả các chương gắn với storyId này
        return chapterRepository.findByStoryId(storyId);
    }
    @Override
    @Transactional
    public Chapter updateChapter(Long chapterId, ChapterRequest request) {
        Chapter chapter = chapterRepository.findById(chapterId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy chương với ID: " + chapterId));

        chapter.setChapterNumber(request.getChapterNumber());
        chapter.setTitle(request.getTitle());
        chapter.setContent(request.getContent()); // Cập nhật lại nội dung chữ siêu dài

        return chapterRepository.save(chapter);
    }

    @Override
    @Transactional
    public void deleteChapter(Long chapterId) {
        if (!chapterRepository.existsById(chapterId)) {
            throw new RuntimeException("Không tìm thấy chương với ID: " + chapterId);
        }
        chapterRepository.deleteById(chapterId);
    }
    @Override
    public List<Story> getAllStories() {
        return storyRepository.findAll(); // Hoặc repo tương ứng của ông
    }
    @Override
    public Story getStoryById(Long storyId) {
        return storyRepository.findById(storyId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy truyện"));
    }

    @Override
    public Chapter getChapterById(Long chapterId) {
        return chapterRepository.findById(chapterId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy chương"));
    }
}