package com.shteydle.top.reviews.service;

import com.shteydle.top.reviews.dto.ReviewDto;
import com.shteydle.top.reviews.entity.Review;
import com.shteydle.top.reviews.repository.CompanyRepository;
import com.shteydle.top.reviews.repository.ReviewRepository;
import com.shteydle.top.reviews.repository.UserRepository;
import com.shteydle.top.reviews.utils.MappingUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ReviewService {
    private final MappingUtils mappingUtils;
    private final CompanyRepository companyRepository;
    private final UserRepository userRepository;
    private ReviewRepository reviewRepository;

    @Autowired

    public ReviewService(ReviewRepository reviewRepository, MappingUtils mappingUtils, CompanyRepository companyRepository, UserRepository userRepository) {
        this.reviewRepository = reviewRepository;
        this.mappingUtils = mappingUtils;
        this.companyRepository = companyRepository;
        this.userRepository = userRepository;
    }

    public List<Review> findAll(Long companyId) {
        return reviewRepository.findByCompanyId(companyId);
    }

    public Double getRating(Long companyId) {
        return reviewRepository.avgRatingByCompanyId(companyId);
    }

    public void updateReview(ReviewDto reviewdto) {
        Review review = mappingUtils.mapToReview(reviewdto);
        review.setCompany(companyRepository.findCompanyByCompanyId(reviewdto.getCompanyId()));
        review.setUser(userRepository.findUserByUserId(reviewdto.getUserId()));
        reviewRepository.save(review);
    }

    public ReviewDto showReview(Long id) {
        return mappingUtils.mapToReviewDto(reviewRepository.findById(id).orElseThrow());
    }
}
