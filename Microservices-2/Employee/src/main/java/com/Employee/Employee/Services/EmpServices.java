package com.Employee.Employee.Services;

import com.Employee.Employee.Dto.APIResponseDto;
import com.Employee.Employee.Dto.CompanyDto;
import com.Employee.Employee.Dto.EmployeeDto;
import com.Employee.Employee.Entity.Employees;
import com.Employee.Employee.Repository.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class EmpServices {
    @Autowired
    private EmployeeRepo employeeRepo;
//    @Autowired
//    private RestTemplate restTemplate;
    @Autowired
    private WebClient webClient;
//    @Autowired
//    private ApiClient apiClient;

    public EmployeeDto saveEmp(EmployeeDto employeeDto){
        Employees employees=new Employees(
                employeeDto.getId(),
                employeeDto.getName(),
                employeeDto.getRole(),
                employeeDto.getSalary(),
                employeeDto.getCompanyCode()
        );
        Employees employees1=employeeRepo.save(employees);
        EmployeeDto employeeDto1=new EmployeeDto(
                employees1.getId(),
                employees1.getName(),
                employees1.getRole(),
                employees1.getSalary(),
                employees1.getCompanyCode()
        );
        return employeeDto1;
    }

    public APIResponseDto getEmp(Long id){
        Employees employees=employeeRepo.findByid(id);

//        ResponseEntity<CompanyDto> responseEntity=restTemplate.getForEntity("http://localhost:1947/Company/"+employees.getCompanyCode()
//                ,CompanyDto.class);
//        CompanyDto companyDto=responseEntity.getBody();

        CompanyDto companyDto=webClient.get()
                .uri("http://localhost:1947/Company/"+employees.getCompanyCode())
                .retrieve()
                .bodyToMono(CompanyDto.class)
                .block();

     //   CompanyDto companyDto=apiClient.getcompany(employees.getCompanyCode());


        EmployeeDto employeeDto=new EmployeeDto(
                employees.getId(),
                employees.getName(),
                employees.getRole(),
                employees.getSalary(),
                employees.getCompanyCode()
        );
        APIResponseDto apiResponseDto=new APIResponseDto();
        apiResponseDto.setCompanyDto(companyDto);
        apiResponseDto.setEmployeeDto(employeeDto);

        return apiResponseDto;
    }
}
