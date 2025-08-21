package com.shteydle.top.reviews.service;

import com.shteydle.top.reviews.entity.Photo;
import com.shteydle.top.reviews.repository.PhotoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PhotoService {
    private final PhotoRepository repository;

    @Autowired
    public PhotoService(PhotoRepository repository) {
        this.repository = repository;
    }

    public List<Photo> findAll(Long companyId) {
        return repository.findByCompanyId(companyId);
    }
}
