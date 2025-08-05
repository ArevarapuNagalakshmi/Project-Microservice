package com.TeamLeader.TeamLeader.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.util.Objects;

@Entity
public class TeamLeadEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private String name;
    private String role;
    private  String salary;
    private String managerCode;

    public TeamLeadEntity(Long id, String name, String role, String salary, String managerCode) {
        this.id = id;
        this.name = name;
        this.role = role;
        this.salary = salary;
        this.managerCode = managerCode;
    }

    public TeamLeadEntity() {
        super();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        TeamLeadEntity that = (TeamLeadEntity) o;
        return Objects.equals(id, that.id) && Objects.equals(name, that.name) && Objects.equals(role, that.role) && Objects.equals(salary, that.salary) && Objects.equals(managerCode, that.managerCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, role, salary, managerCode);
    }

    @Override
    public String toString() {
        return "TeamLeadEntity{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", role='" + role + '\'' +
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

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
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
