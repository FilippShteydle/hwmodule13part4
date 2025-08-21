package com.shteydle.top.reviews.dto;

import lombok.Data;
import lombok.Value;

@Data
public class ReviewDto {
    private Long id;
    private String title;
    private String content;
    private Double rating;
    private Long companyId;
    private Long userId;
}
