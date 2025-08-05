package com.Tree.Trees.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.util.Objects;

@Entity
public class TreeEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Long id;
    private String name;
    private String type;
    private String shape;
    private String plantCode;



    public TreeEntity(Long id, String name, String type, String shape, String plantCode) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.shape = shape;
        this.plantCode = plantCode;
    }
    public TreeEntity() {
        super();
    }



    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        TreeEntity that = (TreeEntity) o;
        return Objects.equals(id, that.id) && Objects.equals(name, that.name) && Objects.equals(type, that.type) && Objects.equals(shape, that.shape) && Objects.equals(plantCode, that.plantCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, type, shape, plantCode);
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

    public String getShape() {
        return shape;
    }

    public void setShape(String shape) {
        this.shape = shape;
    }

    public String getPlantCode() {
        return plantCode;
    }

    public void setPlantCode(String plantCode) {
        this.plantCode = plantCode;
    }

    @Override
    public String toString() {
        return "TreeEntity{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", type='" + type + '\'' +
                ", shape='" + shape + '\'' +
                ", plantCode='" + plantCode + '\'' +
                '}';
    }
}
