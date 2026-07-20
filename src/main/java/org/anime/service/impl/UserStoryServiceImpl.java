package org.anime.service.impl;

import org.anime.entity.Genre;
import org.anime.entity.Story;
import org.anime.repository.GenreRepository;
import org.anime.repository.StoryRepository;
import org.anime.service.UserStoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class UserStoryServiceImpl implements UserStoryService {

    @Autowired
    private StoryRepository storyRepository;

    @Autowired
    private GenreRepository genreRepository;

    @Autowired
    private org.anime.repository.ChapterRepository chapterRepository;

    @Autowired
    private org.anime.repository.CommentRepository commentRepository;

    @Autowired
    private org.anime.repository.UserRepository userRepository;

    @Autowired
    private org.anime.repository.FavoriteRepository favoriteRepository;

    @Autowired
    private org.anime.repository.ReadingHistoryRepository readingHistoryRepository;

    @Override
    public List<Story> getAllStoriesForUser() {
        return storyRepository.findAll();
    }

    @Override
    public List<Genre> getAllGenresForUser() {
        return genreRepository.findAll();
    }

    @Override
    public List<Story> searchStories(String keyword) {
        return storyRepository.findByTitleContainingIgnoreCase(keyword);
    }

    @Override
    public Story getStoryDetailForUser(Long storyId) {
        return storyRepository.findById(storyId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy bộ truyện có ID: " + storyId));
    }

    @Override
    public org.anime.entity.Chapter getChapterDetailForUser(Long chapterId) {
        return chapterRepository.findById(chapterId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy chương truyện có ID: " + chapterId));
    }

    @Override
    public org.anime.entity.Comment addComment(Long storyId, String username, String content) {
        var story = storyRepository.findById(storyId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy truyện"));
        var user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User không tồn tại"));

        var comment = new org.anime.entity.Comment();
        comment.setContent(content);
        comment.setStory(story);
        comment.setUser(user);
        comment.setCreatedAt(LocalDateTime.now());

        return commentRepository.save(comment);
    }

    @Override
    public List<org.anime.entity.Comment> getCommentsByStory(Long storyId) {
        return commentRepository.findByStoryIdOrderByCreatedAtDesc(storyId);
    }

    @Override
    public String toggleFavorite(Long storyId, String username) {
        var user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User không tồn tại"));
        var story = storyRepository.findById(storyId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy truyện"));

        var existingFav = favoriteRepository.findByUserIdAndStoryId(user.getId(), storyId);

        if (existingFav.isPresent()) {
            favoriteRepository.delete(existingFav.get());
            return "Đã xóa khỏi danh sách yêu thích!";
        } else {
            var fav = new org.anime.entity.Favorite();
            fav.setUser(user);
            fav.setStory(story);
            fav.setCreatedAt(LocalDateTime.now());
            favoriteRepository.save(fav);
            return "Đã thêm vào danh sách yêu thích!";
        }
    }

    @Override
    public List<org.anime.entity.Story> getUserFavorites(String username) {
        var user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User không tồn tại"));

        return favoriteRepository.findByUserId(user.getId()).stream()
                .map(org.anime.entity.Favorite::getStory)
                .toList();
    }

    @Override
    public void saveOrUpdateHistory(String username, Long chapterId) {
        var user = userRepository.findByUsername(username).orElse(null);
        if (user == null) return;

        var chapter = chapterRepository.findById(chapterId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy chương truyện"));
        var story = chapter.getStory();

        var existingHistory = readingHistoryRepository.findByUserIdAndStoryId(user.getId(), story.getId());

        if (existingHistory.isPresent()) {
            var history = existingHistory.get();
            history.setChapter(chapter);
            history.setReadAt(LocalDateTime.now());
            readingHistoryRepository.save(history);
        } else {
            var history = new org.anime.entity.ReadingHistory();
            history.setUser(user);
            history.setStory(story);
            history.setChapter(chapter);
            history.setReadAt(LocalDateTime.now());
            readingHistoryRepository.save(history);
        }
    }

    @Override
    public List<org.anime.entity.ReadingHistory> getUserHistory(String username) {
        var user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User không tồn tại"));
        return readingHistoryRepository.findByUserIdOrderByReadAtDesc(user.getId());
    }

    @Override
    public Page<Story> getStoriesWithPagination(String keyword, Long genreId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
        String searchKeyword = (keyword != null && !keyword.trim().isEmpty()) ? keyword.trim() : null;
        return storyRepository.searchStoriesAdvanced(searchKeyword, genreId, pageable);
    }

    // ==================== METHOD MỚI ====================
    @Override
    public void deleteComment(Long commentId, String username) {
        var comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy bình luận"));

        var user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy user"));

        boolean isAdmin = user.getRole().name().equals("ADMIN");
        boolean isOwner = comment.getUser().getId().equals(user.getId());

        if (!isAdmin && !isOwner) {
            throw new RuntimeException("Bạn không có quyền xóa bình luận này.");
        }

        commentRepository.delete(comment);
    }
}