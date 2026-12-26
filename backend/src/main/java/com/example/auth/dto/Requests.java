package com.example.auth.dto;
import jakarta.validation.constraints.*;
public class Requests {
 public record Register(@NotBlank @Size(max=100) String name,@NotBlank @Email String email,@NotBlank @Size(min=8,max=72) String password,@Size(max=30) String phone){}
 public record Login(@NotBlank @Email String email,@NotBlank String password){}
 public record ProfileUpdate(@NotBlank @Size(max=100) String name,@Size(max=30) String phone,@Size(max=500) String bio){}
 public record ChangePassword(@NotBlank String currentPassword,@NotBlank @Size(min=8,max=72) String newPassword){}
 public record ForgotPassword(@NotBlank @Email String email){}
 public record ResetPassword(@NotBlank String token,@NotBlank @Size(min=8,max=72) String newPassword){}
}
