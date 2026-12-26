package com.example.auth.controller;
import com.example.auth.dto.*;import com.example.auth.service.AuthService;import jakarta.validation.Valid;import org.springframework.security.core.Authentication;import org.springframework.web.bind.annotation.*;import java.util.Map;
@RestController @RequestMapping("/api/profile") public class ProfileController {
 private final AuthService service;public ProfileController(AuthService s){service=s;}
 @GetMapping public UserResponse profile(Authentication a){return service.profile(a.getName());}
 @PutMapping public UserResponse update(Authentication a,@Valid @RequestBody Requests.ProfileUpdate r){return service.update(a.getName(),r);}
 @PutMapping("/change-password") public Map<String,String> change(Authentication a,@Valid @RequestBody Requests.ChangePassword r){service.changePassword(a.getName(),r);return Map.of("message","Password changed successfully");}
}
