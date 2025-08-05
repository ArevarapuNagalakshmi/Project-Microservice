package com.CollegeData.CollegeData.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.util.Objects;

@Entity
public class CollegeEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private String name;
    private String location;
    private String fees;
    private String collegeCode;

    public CollegeEntity(Long id, String name, String location, String fees, String collegeCode) {
        this.id = id;
        this.name = name;
        this.location = location;
        this.fees = fees;
        this.collegeCode = collegeCode;
    }

    public CollegeEntity() {
        super();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        CollegeEntity that = (CollegeEntity) o;
        return Objects.equals(id, that.id) && Objects.equals(name, that.name) && Objects.equals(location, that.location) && Objects.equals(fees, that.fees) && Objects.equals(collegeCode, that.collegeCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, location, fees, collegeCode);
    }

    @Override
    public String toString() {
        return "CollegeEntity{" +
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
