package com.Plant.Plants.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.util.Objects;

@Entity
public class PlantEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private String name;
    private String type;
    private String lifespan;
    private String plantCode;


    public PlantEntity(Long id, String name, String type, String lifespan, String plantCode) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.lifespan = lifespan;
        this.plantCode = plantCode;
    }

    public PlantEntity() {
        super();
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

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getLifespan() {
        return lifespan;
    }

    public void setLifespan(String lifespan) {
        this.lifespan = lifespan;
    }

    public String getPlantCode() {
        return plantCode;
    }

    public void setPlantCode(String plantCode) {
        this.plantCode = plantCode;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        PlantEntity that = (PlantEntity) o;
        return Objects.equals(id, that.id) && Objects.equals(name, that.name) && Objects.equals(type, that.type) && Objects.equals(lifespan, that.lifespan) && Objects.equals(plantCode, that.plantCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, type, lifespan, plantCode);
    }

    @Override
    public String toString() {
        return "PlantEntity{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", type='" + type + '\'' +
                ", lifespan='" + lifespan + '\'' +
                ", plantCode='" + plantCode + '\'' +
                '}';
    }
}
