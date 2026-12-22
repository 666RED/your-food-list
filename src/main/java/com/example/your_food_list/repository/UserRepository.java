package com.example.your_food_list.repository;

import com.example.your_food_list.entity.CustomUser;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<CustomUser, Long> {
  // avoid using null, use Optional
  Optional<CustomUser> findByEmail(String email);

  boolean existsByEmail(String email);
}
