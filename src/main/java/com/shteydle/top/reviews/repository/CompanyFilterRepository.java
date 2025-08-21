package com.shteydle.top.reviews.repository;

import com.shteydle.top.reviews.dto.CompanyFilterDro;
import com.shteydle.top.reviews.entity.Company;

import java.util.List;

public interface CompanyFilterRepository {
    List<Company> find(CompanyFilterDro filter);
}
