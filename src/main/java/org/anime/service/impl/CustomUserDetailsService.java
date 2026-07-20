package org.anime.service.impl;

import org.anime.entity.User;
import org.anime.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.DisabledException;
import org.springframework.security.authentication.LockedException;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;
import java.util.Collections;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    @Autowired
    private UserRepository userRepository;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Không tìm thấy người dùng: " + username));

        // Nếu trạng thái là LOCKED -> Quăng lỗi chặn đăng nhập (trả về 403)
        if (user.getStatus() == org.anime.entity.Status.LOCKED) {
            throw new LockedException("Tài khoản này đã bị khóa!");
        }

        // Nếu trạng thái là INACTIVE -> Quăng lỗi chưa kích hoạt (trả về 403)
        if (user.getStatus() == org.anime.entity.Status.INACTIVE) {
            throw new DisabledException("Tài khoản chưa được kích hoạt hoặc đã tạm dừng!");
        }

        return new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPassword(),
                Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + user.getRole().name()))
        );
    }
}