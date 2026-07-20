package org.anime.dto.request; // Sửa lại package cho đúng dự án của ông

import lombok.Data;

@Data
public class GenreRequest {
    private String name;
    private String description;
}