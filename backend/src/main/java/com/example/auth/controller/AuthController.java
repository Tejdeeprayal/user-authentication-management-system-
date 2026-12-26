package com.example.auth.controller;
import com.example.auth.dto.*;import com.example.auth.service.AuthService;import jakarta.validation.Valid;import org.springframework.beans.factory.annotation.Value;import org.springframework.http.ResponseEntity;import org.springframework.web.bind.annotation.*;import java.util.Map;
@RestController @RequestMapping("/api/auth") public class AuthController {
 private final AuthService service;private final String frontend;
 public AuthController(AuthService s,@Value("${app.frontend-url}") String f){service=s;frontend=f;}
 @PostMapping("/register") public UserResponse register(@Valid @RequestBody Requests.Register r){return service.register(r);}
 @PostMapping("/login") public Map<String,String> login(@Valid @RequestBody Requests.Login r){return Map.of("token",service.login(r));}
 @PostMapping("/logout") public Map<String,String> logout(){return Map.of("message","Logged out. Remove the access token from the client.");}
 @PostMapping("/forgot-password") public ResponseEntity<?> forgot(@Valid @RequestBody Requests.ForgotPassword r){String token=service.forgot(r.email());if(token==null)return ResponseEntity.ok(Map.of("message","If the account exists, password reset instructions have been generated."));System.out.println("PASSWORD RESET LINK (development only): "+frontend+"/reset-password?token="+token);return ResponseEntity.ok(Map.of("message","If the account exists, password reset instructions have been generated.","developmentResetToken",token));}
 @PostMapping("/reset-password") public Map<String,String> reset(@Valid @RequestBody Requests.ResetPassword r){service.reset(r);return Map.of("message","Password has been reset successfully");}
}
