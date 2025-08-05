package com.TeamLeader.TeamLeader.Dto;

import java.util.Objects;

public class ManagerDto {
    private Long id;
    private String name;
    private String project;
    private  String salary;
    private String managerCode;
    public ManagerDto(Long id, String name, String project, String salary, String managerCode) {
        this.id = id;
        this.name = name;
        this.project = project;
        this.salary = salary;
        this.managerCode = managerCode;
    }

    public ManagerDto() {
        super();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        ManagerDto that = (ManagerDto) o;
        return Objects.equals(id, that.id) && Objects.equals(name, that.name) && Objects.equals(project, that.project) && Objects.equals(salary, that.salary) && Objects.equals(managerCode, that.managerCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, project, salary, managerCode);
    }

    @Override
    public String toString() {
        return "ManagerDto{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", project='" + project + '\'' +
                ", salary='" + salary + '\'' +
                ", managerCode='" + managerCode + '\'' +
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

    public String getProject() {
        return project;
    }

    public void setProject(String project) {
        this.project = project;
    }

    public String getSalary() {
        return salary;
    }

    public void setSalary(String salary) {
        this.salary = salary;
    }

    public String getManagerCode() {
        return managerCode;
    }

    public void setManagerCode(String managerCode) {
        this.managerCode = managerCode;
    }
}
