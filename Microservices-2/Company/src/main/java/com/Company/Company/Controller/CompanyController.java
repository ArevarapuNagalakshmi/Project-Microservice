package com.Company.Company.Controller;

import com.Company.Company.Dto.CompanyDto;
import com.Company.Company.Services.CompanyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/Company")
public class CompanyController {
    @Autowired
    private CompanyService companyService;

    @PostMapping("/savePlants")
    public ResponseEntity<CompanyDto>saveplants(@RequestBody CompanyDto companyDto){
       CompanyDto companyDto1=companyService.saveCompany(companyDto);
        return new ResponseEntity<CompanyDto>(companyDto1, HttpStatus.CREATED);
    }
    @GetMapping("/{companyCode}")
    public ResponseEntity<CompanyDto>getplants(@PathVariable String companyCode){
        CompanyDto companyDto=companyService.getCompany(companyCode);
        return new ResponseEntity<CompanyDto>(companyDto,HttpStatus.OK);
    }
}
