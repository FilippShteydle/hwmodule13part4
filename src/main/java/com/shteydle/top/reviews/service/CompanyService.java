package com.shteydle.top.reviews.service;

import com.shteydle.top.reviews.dto.CompanyFilterDro;
import com.shteydle.top.reviews.entity.Company;
import com.shteydle.top.reviews.repository.CompanyFilterRepository;
import com.shteydle.top.reviews.repository.CompanyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CompanyService {
    private final CompanyRepository companyRepository;

    @Autowired
    public CompanyService(CompanyRepository companyRepository) {
        this.companyRepository = companyRepository;
    }

    public Company getCompany(Long id) {
        /*System.out.println(companyRepository.findById(id));*/
        return companyRepository.findById(id).orElseThrow();
    }

    public List<Company> getAllCompany() {
        return companyRepository.findAll();
    }

    public Page<Company> getAllCompany(Pageable pageable) {
        return companyRepository.findAll(pageable);
    }

    public List<String> find(String keyword) {
        return companyRepository.findAllCompanyNames(keyword);
    }

    public List<Company> findByNameAndAddress(CompanyFilterDro filter) {
        return companyRepository.find(filter);
    }
}
