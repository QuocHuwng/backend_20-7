package org.anime.service;

import org.anime.entity.Story;
import org.anime.repository.StoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
public class StoryService {

    @Autowired
    private CloudinaryService cloudinaryService;

    @Autowired
    private StoryRepository storyRepository;

    // ====================== UPLOAD ẢNH RIÊNG ======================
    public String uploadCoverImage(MultipartFile file) throws IOException {
        if (file == null || file.isEmpty()) {
            throw new RuntimeException("File ảnh không được để trống");
        }

        return cloudinaryService.uploadImage(file);
    }

    // Giữ lại hàm này để sau này dùng (không bắt buộc)
    public Story saveStoryWithImage(Story story, MultipartFile coverImage) throws IOException {
        if (coverImage != null && !coverImage.isEmpty()) {
            String imageUrl = cloudinaryService.uploadImage(coverImage);
            story.setCoverImage(imageUrl);
        }
        return storyRepository.save(story);
    }
}