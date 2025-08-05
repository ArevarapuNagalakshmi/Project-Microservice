package com.Hod.Hod.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.util.Objects;

@Entity
public class HodEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private String name;
    private String branch;
    private String subject;
    private String salary;
    private String hodCode;

    public HodEntity(Long id, String name, String branch, String subject, String salary, String hodCode) {
        this.id = id;
        this.name = name;
        this.branch = branch;
        this.subject = subject;
        this.salary = salary;
        this.hodCode = hodCode;
    }

    public HodEntity() {
        super();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        HodEntity hodEntity = (HodEntity) o;
        return Objects.equals(id, hodEntity.id) && Objects.equals(name, hodEntity.name) && Objects.equals(branch, hodEntity.branch) && Objects.equals(subject, hodEntity.subject) && Objects.equals(salary, hodEntity.salary) && Objects.equals(hodCode, hodEntity.hodCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, branch, subject, salary, hodCode);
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

    @Override
    public String toString() {
        return "HodEntity{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", branch='" + branch + '\'' +
                ", subject='" + subject + '\'' +
                ", salary='" + salary + '\'' +
                ", hodCode='" + hodCode + '\'' +
                '}';
    }
}
