package com.SchoolData.SchoolData.Dto;

public class APIResponseDto {
    private CollegeDto collegeDto;
    private SchoolDto schoolDto;

    public APIResponseDto(CollegeDto collegeDto, SchoolDto schoolDto) {
        this.collegeDto = collegeDto;
        this.schoolDto = schoolDto;
    }

    public APIResponseDto() {
    }

    public CollegeDto getCollegeDto() {
        return collegeDto;
    }

    public void setCollegeDto(CollegeDto collegeDto) {
        this.collegeDto = collegeDto;
    }

    public SchoolDto getSchoolDto() {
        return schoolDto;
    }

    public void setSchoolDto(SchoolDto schoolDto) {
        this.schoolDto = schoolDto;
    }
}
