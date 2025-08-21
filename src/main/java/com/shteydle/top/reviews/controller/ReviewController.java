package com.shteydle.top.reviews.controller;

import com.shteydle.top.reviews.dto.ReviewDto;
import com.shteydle.top.reviews.entity.Review;
import com.shteydle.top.reviews.service.CompanyService;
import com.shteydle.top.reviews.service.ReviewService;
import com.shteydle.top.reviews.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("reviews")
public class ReviewController {
    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;

    }

    @PutMapping("/{id}/edit")
    public String editReview(@ModelAttribute ReviewDto review) {
        reviewService.updateReview(review);
        return "redirect:/companies/" + review.getCompanyId() + "/reviews";
    }
    @GetMapping("/{id}")
    public String showReview(@PathVariable Long id, Model model) {
        model.addAttribute("review", reviewService.showReview(id));
        return "/review/edit";
    }
}
