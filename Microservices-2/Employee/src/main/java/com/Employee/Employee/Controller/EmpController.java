package com.Employee.Employee.Controller;

import com.Employee.Employee.Dto.APIResponseDto;
import com.Employee.Employee.Dto.EmployeeDto;
import com.Employee.Employee.Services.EmpServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/Employees")
public class EmpController {
    @Autowired
    private EmpServices empServices;

    @PostMapping("/saveEmployee")
    public ResponseEntity<EmployeeDto>saveEmp(@RequestBody EmployeeDto employeeDto){
        EmployeeDto employeeDto1=empServices.saveEmp(employeeDto);
        return new ResponseEntity<EmployeeDto>(employeeDto1, HttpStatus.CREATED);
    }
    @GetMapping("/{id}")
    public ResponseEntity<APIResponseDto>getEmp(@PathVariable Long id){
        APIResponseDto apiResponseDto=empServices.getEmp(id);
        return new ResponseEntity<APIResponseDto>(apiResponseDto,HttpStatus.OK);
    }
}
