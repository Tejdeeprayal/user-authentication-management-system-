package com.example.auth.dto;
import com.example.auth.entity.User; import java.time.LocalDateTime;
public record UserResponse(Long id,String name,String email,String phone,String bio,String role,boolean active,LocalDateTime createdAt) {
 public static UserResponse from(User u){return new UserResponse(u.getId(),u.getName(),u.getEmail(),u.getPhone(),u.getBio(),u.getRole(),u.isActive(),u.getCreatedAt());}
}
