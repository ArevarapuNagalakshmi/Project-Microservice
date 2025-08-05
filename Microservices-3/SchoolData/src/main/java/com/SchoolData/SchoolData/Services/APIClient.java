package com.SchoolData.SchoolData.Services;


import com.SchoolData.SchoolData.Dto.CollegeDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "College", url = "http://localhost:1951/College/")
public interface APIClient {
    @GetMapping("{collegeCode}")
    CollegeDto getcollege(@PathVariable String collegeCode);
}
