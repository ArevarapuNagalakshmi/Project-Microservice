package com.Teacher.Teacher.Controller;

import com.Teacher.Teacher.Dto.TeacherDto;
import com.Teacher.Teacher.Services.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/Teachers")
public class TeacherController {
    @Autowired
    private TeacherService teacherService;

    @PostMapping("/saveTeacher")
    public ResponseEntity<TeacherDto>saveTeacher(@RequestBody TeacherDto teacherDto){
        TeacherDto teacherDto1=teacherService.saveTeacher(teacherDto);
        return new ResponseEntity<>(teacherDto1, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TeacherDto>getTeacher(@PathVariable Long id){
        TeacherDto teacherDto=teacherService.getTeacher(id);
        return new ResponseEntity<>(teacherDto,HttpStatus.OK);
    }
}
