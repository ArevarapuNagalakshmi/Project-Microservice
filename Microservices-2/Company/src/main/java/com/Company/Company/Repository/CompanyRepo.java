package com.Company.Company.Repository;

import com.Company.Company.Entity.CompanyEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CompanyRepo extends JpaRepository<CompanyEntity,String> {
    CompanyEntity findBycompanyCode(String companyCode);
}
