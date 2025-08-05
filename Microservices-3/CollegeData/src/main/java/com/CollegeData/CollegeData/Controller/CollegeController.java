package com.CollegeData.CollegeData.Controller;


import com.CollegeData.CollegeData.Dto.CollegeDto;
import com.CollegeData.CollegeData.Services.CollegeServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/College")
public class CollegeController {
    @Autowired
    private CollegeServices collegeServices;

    @PostMapping("/savecollege")
    public ResponseEntity<CollegeDto>savecollege(@RequestBody CollegeDto collegeDto){
        CollegeDto collegeDto1=collegeServices.saveCollege(collegeDto);
        return new ResponseEntity<>(collegeDto1, HttpStatus.CREATED);
    }

    @GetMapping("/{collegeCode}")
    public ResponseEntity<CollegeDto>getCollege(@PathVariable String collegeCode){
        CollegeDto collegeDto=collegeServices.getCollege(collegeCode);
        return new ResponseEntity<>(collegeDto,HttpStatus.OK);
    }

}

