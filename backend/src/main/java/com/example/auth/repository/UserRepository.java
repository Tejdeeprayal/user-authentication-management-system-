package com.example.auth.repository;
import com.example.auth.entity.User; import org.springframework.data.jpa.repository.*; import org.springframework.data.repository.query.Param; import java.util.*;
public interface UserRepository extends JpaRepository<User,Long>, JpaSpecificationExecutor<User> {
 Optional<User> findByEmail(String email); boolean existsByEmail(String email);
 @Query("select u from User u where (:q is null or lower(u.name) like lower(concat('%',:q,'%')) or lower(u.email) like lower(concat('%',:q,'%'))) and (:role is null or u.role=:role) and (:active is null or u.active=:active)")
 org.springframework.data.domain.Page<User> search(@Param("q") String q,@Param("role") String role,@Param("active") Boolean active,org.springframework.data.domain.Pageable pageable);
}
