package com.Teacher.Teacher.Dto;

public class APiResponseDto {
    private HodDto hodDto;
    private TeacherDto teacherDto;

    public APiResponseDto(HodDto hodDto, TeacherDto teacherDto) {
        this.hodDto = hodDto;
        this.teacherDto = teacherDto;
    }

    public APiResponseDto() {
    }

    public HodDto getHodDto() {
        return hodDto;
    }

    public void setHodDto(HodDto hodDto) {
        this.hodDto = hodDto;
    }

    public TeacherDto getTeacherDto() {
        return teacherDto;
    }

    public void setTeacherDto(TeacherDto teacherDto) {
        this.teacherDto = teacherDto;
    }
}
