package com.example.auth.entity;
import jakarta.persistence.*; import java.time.LocalDateTime;
@Entity @Table(name="password_reset_tokens")
public class PasswordResetToken {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Column(nullable=false,unique=true) private String token;
 @ManyToOne(optional=false) private User user;
 @Column(nullable=false) private LocalDateTime expiresAt;
 private boolean used=false;
 public Long getId(){return id;} public String getToken(){return token;} public void setToken(String v){token=v;} public User getUser(){return user;} public void setUser(User v){user=v;}
 public LocalDateTime getExpiresAt(){return expiresAt;} public void setExpiresAt(LocalDateTime v){expiresAt=v;} public boolean isUsed(){return used;} public void setUsed(boolean v){used=v;}
}
