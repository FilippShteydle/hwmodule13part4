package com.shteydle.top.reviews.repository;

import com.shteydle.top.reviews.dto.CompanyFilterDro;
import com.shteydle.top.reviews.entity.Company;
import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CompanyFilterRepositoryImpl implements CompanyFilterRepository {
    private EntityManager entityManager;

    public CompanyFilterRepositoryImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    public List<Company> find(CompanyFilterDro filter) {
        CriteriaBuilder criteriaBuilder = entityManager.getCriteriaBuilder();
        CriteriaQuery<Company> query = criteriaBuilder.createQuery(Company.class);
        Root<Company> root = query.from(Company.class);
        query.select(root);

        List<Predicate> predicates = new ArrayList<>();
        if (filter.getName() != null && !filter.getName().isEmpty()) {
            predicates.add(criteriaBuilder.like(root.get("name"), filter.getName()));
        }
        if (filter.getAddress() != null && !filter.getAddress().isEmpty()) {
            predicates.add(criteriaBuilder.like(root.get("address"), filter.getAddress()));
        }
        query.where(predicates.toArray(new Predicate[predicates.size()]));

        return entityManager.createQuery(query).getResultList();
    }
}
