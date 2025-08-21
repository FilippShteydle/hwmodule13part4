package com.shteydle.top.reviews.repository;

import com.shteydle.top.reviews.entity.Company;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CompanyRepository extends JpaRepository<Company, Long>, CompanyFilterRepository {
    @Query(value = "from Company c where c.id = :id")
    Company findCompanyByCompanyId(Long id);
    @Query(value = "SELECT name from companies where upper(name) like concat(upper(:keyword), '%')", nativeQuery = true)
    List<String> findAllCompanyNames(String keyword);

}
