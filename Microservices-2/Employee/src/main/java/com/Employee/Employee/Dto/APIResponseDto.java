package com.Employee.Employee.Dto;

public class APIResponseDto {
    private CompanyDto companyDto;
    private EmployeeDto employeeDto;

    public APIResponseDto(CompanyDto companyDto, EmployeeDto employeeDto) {
        this.companyDto = companyDto;
        this.employeeDto = employeeDto;
    }

    public APIResponseDto() {
    }

    public CompanyDto getCompanyDto() {
        return companyDto;
    }

    public void setCompanyDto(CompanyDto companyDto) {
        this.companyDto = companyDto;
    }

    public EmployeeDto getEmployeeDto() {
        return employeeDto;
    }

    public void setEmployeeDto(EmployeeDto employeeDto) {
        this.employeeDto = employeeDto;
    }
}
