package com.Teacher.Teacher.Services;

import com.Teacher.Teacher.Dto.HodDto;
import com.Teacher.Teacher.Dto.TeacherDto;
import com.Teacher.Teacher.Entity.TeacherEntity;
import com.Teacher.Teacher.Repository.TeacherRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class TeacherService {
    @Autowired
    private TeacherRepo teacherRepo;
    @Autowired
    private RestTemplate restTemplate;

    public TeacherDto saveTeacher(TeacherDto teacherDto){
        TeacherEntity teacherEntity=new TeacherEntity(
                teacherDto.getId(),
                teacherDto.getName(),
                teacherDto.getBranch(),
                teacherDto.getSubject(),
                teacherDto.getSalary(),
                teacherDto.getHodCode()
        );
        TeacherEntity teacherEntity1=teacherRepo.save(teacherEntity);
        TeacherDto teacherDto1=new TeacherDto(
                teacherEntity1.getId(),
                teacherEntity1.getName(),
                teacherEntity1.getBranch(),
                teacherEntity1.getSubject(),
                teacherEntity1.getSalary(),
                teacherEntity1.getHodCode()
        );
        return teacherDto1;
    }
    public TeacherDto getTeacher(Long id){
        TeacherEntity teacherEntity=teacherRepo.findByid(id);



        TeacherDto teacherDto=new TeacherDto(
                teacherEntity.getId(),
                teacherEntity.getName(),
                teacherEntity.getBranch(),
                teacherEntity.getSubject(),
                teacherEntity.getSalary(),
                teacherEntity.getHodCode()
        );
        return teacherDto;
    }
}
