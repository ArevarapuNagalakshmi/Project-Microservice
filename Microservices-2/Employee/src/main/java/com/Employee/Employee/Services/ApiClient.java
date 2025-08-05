package com.Employee.Employee.Services;

import com.Employee.Employee.Dto.CompanyDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

//@FeignClient(name = "Company", url = "http://localhost:1947/Company/")

public interface ApiClient {
    @GetMapping("{companyCode}")
    CompanyDto getcompany(@PathVariable String companyCode);
}
