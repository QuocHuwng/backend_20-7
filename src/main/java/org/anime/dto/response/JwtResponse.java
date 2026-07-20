package org.anime.dto.response;

import lombok.Data;

@Data
public class JwtResponse {
    private String token;
    private String type = "Bearer";
    private String refreshToken; // Biến hứng Refresh Token dài hạn
    private Long id;
    private String username;
    private String email;
    private String role;

    // Viết tường minh Constructor để AuthController gọi không bị lệch pha tham số
    public JwtResponse(String token, String type, String refreshToken, Long id, String username, String email, String role) {
        this.token = token;
        this.type = type;
        this.refreshToken = refreshToken;
        this.id = id;
        this.username = username;
        this.email = email;
        this.role = role;
    }
}