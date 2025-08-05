package com.SchoolData.SchoolData.Controller;

import com.SchoolData.SchoolData.Dto.APIResponseDto;
import com.SchoolData.SchoolData.Dto.SchoolDto;
import com.SchoolData.SchoolData.Services.SchoolService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/School")
public class SchoolController {
    @Autowired
    private SchoolService schoolService;

    @PostMapping("/saveSchool")
    public ResponseEntity<SchoolDto>saveSchool(@RequestBody SchoolDto schoolDto){
        SchoolDto schoolDto1=schoolService.saveschool(schoolDto);
        return new ResponseEntity<>(schoolDto1, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<APIResponseDto>getSchool(@PathVariable Long id){
        APIResponseDto apiResponseDto=schoolService.getschool(id);
        return new ResponseEntity<>(apiResponseDto,HttpStatus.OK);
    }
}
