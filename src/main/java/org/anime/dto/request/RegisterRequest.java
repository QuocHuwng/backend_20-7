package org.anime.dto.request;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class RegisterRequest {

    @NotBlank(message = "Tên đăng nhập không được để trống!")
    @Size(min = 3, max = 50, message = "Tên đăng nhập phải từ 3 đến 50 ký tự!")
    @Pattern(regexp = "^[a-zA-Z0-9_]*$", message = "Tên đăng nhập không được chứa khoảng trắng hoặc ký tự đặc biệt!")
    private String username;

    @NotBlank(message = "Email không được để trống!")
    @Size(max = 100, message = "Email không được vượt quá 100 ký tự!")
    @Email(message = "Định dạng Email không hợp lệ!")
    private String email;

    @NotBlank(message = "Mật khẩu không được để trống!")
    @Size(min = 6, max = 40, message = "Mật khẩu phải từ 6 đến 40 ký tự!")
    private String password;

    @NotBlank(message = "Họ và tên không được để trống!")
    @Size(max = 100, message = "Họ và tên không được vượt quá 100 ký tự!")
    private String fullName;
}