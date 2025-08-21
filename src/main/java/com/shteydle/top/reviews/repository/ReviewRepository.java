package com.shteydle.top.reviews.repository;

import com.shteydle.top.reviews.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findByCompanyId(Long companyId);

    @Query(value = "select avg(r.rating) from Review r where r.company.id = :companyId")
    Double avgRatingByCompanyId(Long companyId);
}
