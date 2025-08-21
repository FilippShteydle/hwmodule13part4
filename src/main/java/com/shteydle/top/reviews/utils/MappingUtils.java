package com.shteydle.top.reviews.utils;

import com.shteydle.top.reviews.dto.ReviewDto;
import com.shteydle.top.reviews.entity.Review;
import org.springframework.stereotype.Service;

@Service
public class MappingUtils {

    public ReviewDto mapToReviewDto(Review review) {
        ReviewDto dto = new ReviewDto();
        dto.setId(review.getId());
        dto.setTitle(review.getTitle());
        dto.setContent(review.getContent());
        dto.setRating(review.getRating());
        dto.setCompanyId(review.getCompany().getId());
        dto.setUserId(review.getUser().getId());
        return dto;
    }

    public Review mapToReview(ReviewDto dto) {
        Review review = new Review();
        review.setId(dto.getId());
        review.setTitle(dto.getTitle());
        review.setContent(dto.getContent());
        review.setRating(dto.getRating());

        return review;
    }
}
