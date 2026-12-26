package com.example.auth.controller;
import com.example.auth.dto.UserResponse;import com.example.auth.entity.User;import com.example.auth.repository.UserRepository;import org.springframework.data.domain.*;import org.springframework.web.bind.annotation.*;import java.util.*;
@RestController @RequestMapping("/api/admin/users") public class AdminController {
 private final UserRepository users;public AdminController(UserRepository u){users=u;}
 @GetMapping public Map<String,Object> list(@RequestParam(defaultValue="") String search,@RequestParam(required=false) String role,@RequestParam(required=false) Boolean active,@RequestParam(defaultValue="0") int page,@RequestParam(defaultValue="10") int size,@RequestParam(defaultValue="createdAt") String sortBy,@RequestParam(defaultValue="desc") String direction){
  if(page<0||size<1||size>100)throw new IllegalArgumentException("Invalid pagination values");Set<String> allowed=Set.of("id","name","email","createdAt");if(!allowed.contains(sortBy))sortBy="createdAt";Sort sort=direction.equalsIgnoreCase("asc")?Sort.by(sortBy).ascending():Sort.by(sortBy).descending();Page<User> p=users.search(search.isBlank()?null:search,role==null||role.isBlank()?null:role,active,PageRequest.of(page,size,sort));return Map.of("content",p.getContent().stream().map(UserResponse::from).toList(),"page",p.getNumber(),"size",p.getSize(),"totalElements",p.getTotalElements(),"totalPages",p.getTotalPages());
 }
 @PatchMapping("/{id}/status") public UserResponse status(@PathVariable Long id,@RequestParam boolean active){User u=users.findById(id).orElseThrow(()->new IllegalArgumentException("User not found"));u.setActive(active);return UserResponse.from(users.save(u));}
}
