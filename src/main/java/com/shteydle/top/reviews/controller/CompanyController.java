package com.shteydle.top.reviews.controller;

import com.shteydle.top.reviews.dto.CompanyFilterDro;
import com.shteydle.top.reviews.entity.Company;
import com.shteydle.top.reviews.entity.Review;
import com.shteydle.top.reviews.service.CompanyService;
import com.shteydle.top.reviews.service.PhotoService;
import com.shteydle.top.reviews.service.ReviewService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/companies")
public class CompanyController {
    private CompanyService companyService;
    private ReviewService reviewService;
    private PhotoService photoService;

    @Autowired
    public CompanyController(CompanyService companyService, ReviewService reviewService, PhotoService photoService) {
        this.companyService = companyService;
        this.reviewService = reviewService;
        this.photoService = photoService;
    }

  /*  @GetMapping
    public String list(@AuthenticationPrincipal UserDetails userDetails, Model model) {

        model.addAttribute("user", userDetails);
        model.addAttribute("companies", companyService.getAllCompany());
        return "company/all";
    }*/

    @GetMapping
    public String list(@RequestParam(defaultValue = "10") int size, @RequestParam(defaultValue = "0") int page, Model model) {
        PageRequest pageRequest = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "name"));
        Page<Company> allCompany = companyService.getAllCompany(pageRequest);

        model.addAttribute("companies", allCompany);
        model.addAttribute("companyFilterDro", new CompanyFilterDro());
        return "company/all";
    }

    @PreAuthorize("hasAnyAuthority('ADMIN', 'USER')")
    @GetMapping("/{id}/reviews")
    public String getReviews(@PathVariable Long id, Model model) {
        model.addAttribute("reviews", reviewService.findAll(id));
        return "/company/reviews";
    }

    @GetMapping("/{id}/description")
    public String getDescription(@PathVariable Long id, Model model) {
        model.addAttribute("description", companyService.getCompany(id).getDescription());
        return "/company/description";
    }

    @GetMapping("/{id}/rating")
    public String getRating(@PathVariable Long id, Model model) {
        model.addAttribute("rating", reviewService.getRating(id));
        return "/company/rating";
    }

    @GetMapping("/{id}/photos")
    public String getPhoto(@PathVariable Long id, Model model) {
        model.addAttribute("photos", photoService.findAll(id));
        return "/company/photos";
    }

    @GetMapping("/search")
    @ResponseBody
    public List<String> search(@RequestParam String term) {
        return companyService.find(term);
    }

    @PostMapping("/filter")
    public String filter(@ModelAttribute CompanyFilterDro companyFilterDro, Model model) {
        model.addAttribute("companies", companyService.findByNameAndAddress(companyFilterDro));
        return "/company/all";
    }
}
