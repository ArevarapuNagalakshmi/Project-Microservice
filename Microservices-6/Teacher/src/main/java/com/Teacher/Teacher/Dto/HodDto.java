package com.Teacher.Teacher.Dto;

import java.util.Objects;

public class HodDto {
    private Long id;
    private String name;
    private String branch;
    private String subject;
    private String salary;
    private String hodCode;

    public HodDto(Long id, String name, String branch, String subject, String salary, String hodCode) {
        this.id = id;
        this.name = name;
        this.branch = branch;
        this.subject = subject;
        this.salary = salary;
        this.hodCode = hodCode;
    }

    public HodDto() {
        super();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        HodDto hodDto = (HodDto) o;
        return Objects.equals(id, hodDto.id) && Objects.equals(name, hodDto.name) && Objects.equals(branch, hodDto.branch) && Objects.equals(subject, hodDto.subject) && Objects.equals(salary, hodDto.salary) && Objects.equals(hodCode, hodDto.hodCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, branch, subject, salary, hodCode);
    }

    @Override
    public String toString() {
        return "HodDto{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", branch='" + branch + '\'' +
                ", subject='" + subject + '\'' +
                ", salary='" + salary + '\'' +
                ", hodCode='" + hodCode + '\'' +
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

    public String getBranch() {
        return branch;
    }

    public void setBranch(String branch) {
        this.branch = branch;
    }

    public String getSubject() {
        return subject;
    }

    public void setSubject(String subject) {
        this.subject = subject;
    }

    public String getSalary() {
        return salary;
    }

    public void setSalary(String salary) {
        this.salary = salary;
    }

    public String getHodCode() {
        return hodCode;
    }

    public void setHodCode(String hodCode) {
        this.hodCode = hodCode;
    }
}
