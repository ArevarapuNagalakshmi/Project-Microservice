package com.Company.Company.Services;

import com.Company.Company.Dto.CompanyDto;
import com.Company.Company.Entity.CompanyEntity;
import com.Company.Company.Repository.CompanyRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CompanyService {
    @Autowired
    private CompanyRepo companyRepo;

    public CompanyDto saveCompany(CompanyDto companyDto){
        CompanyEntity companyEntity=new CompanyEntity(
                companyDto.getId(),
                companyDto.getName(),
                companyDto.getRole(),
                companyDto.getPosition(),
                companyDto.getCompanyCode()
        );
        CompanyEntity companyEntity1=companyRepo.save(companyEntity);
        CompanyDto companyDto1=new CompanyDto(
                companyEntity1.getId(),
                companyEntity1.getName(),
                companyEntity1.getRole(),
                companyEntity1.getPosition(),
                companyEntity1.getCompanyCode()
        );
        return companyDto1;
    }

    public CompanyDto getCompany(String companyCode){
        CompanyEntity companyEntity=companyRepo.findBycompanyCode(companyCode);
        CompanyDto companyDto=new CompanyDto(
                companyEntity.getId(),
                companyEntity.getName(),
                companyEntity.getRole(),
                companyEntity.getPosition(),
                companyEntity.getCompanyCode()
        );

        return companyDto;
    }
}
