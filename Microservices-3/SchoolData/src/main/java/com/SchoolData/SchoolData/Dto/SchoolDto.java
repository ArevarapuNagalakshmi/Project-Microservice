package com.SchoolData.SchoolData.Dto;

import java.util.Objects;

public class SchoolDto {
    private Long id;
    private String name;
    private String location;
    private String fees;
    private String collegeCode;

    public SchoolDto(Long id, String name, String location, String fees, String collegeCode) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.fees = fees;
        this.collegeCode = collegeCode;
    }

    public SchoolDto() {
        super();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        SchoolDto schoolDto = (SchoolDto) o;
        return Objects.equals(id, schoolDto.id) && Objects.equals(name, schoolDto.name) && Objects.equals(location, schoolDto.location) && Objects.equals(fees, schoolDto.fees) && Objects.equals(collegeCode, schoolDto.collegeCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, location, fees, collegeCode);
    }

    @Override
    public String toString() {
        return "SchoolDto{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", location='" + location + '\'' +
                ", fees='" + fees + '\'' +
                ", collegeCode='" + collegeCode + '\'' +
                '}';
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getFees() {
        return fees;
    }

    public void setFees(String fees) {
        this.fees = fees;
    }

    public String getCollegeCode() {
        return collegeCode;
    }

    public void setCollegeCode(String collegeCode) {
        this.collegeCode = collegeCode;
    }
}
