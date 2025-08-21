package com.shteydle.top.reviews.repository;


import com.shteydle.top.reviews.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
    @Query(value = "from User r where r.id = :id")
    User findUserByUserId(Long id);
}
