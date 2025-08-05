package com.Pencil.Pencil.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.util.Objects;

@Entity
public class PencilEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String material;
    private String color;
    private String type;
    private String penCode;

    public PencilEntity(Long id, String name, String material, String color, String type, String penCode) {
        this.id = id;
        this.name = name;
        this.material = material;
        this.color = color;
        this.type = type;
        this.penCode = penCode;
    }

    public PencilEntity() {
        super();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        PencilEntity that = (PencilEntity) o;
        return Objects.equals(id, that.id) && Objects.equals(name, that.name) && Objects.equals(material, that.material) && Objects.equals(color, that.color) && Objects.equals(type, that.type) && Objects.equals(penCode, that.penCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, material, color, type, penCode);
    }

    @Override
    public String toString() {
        return "PencilEntity{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", material='" + material + '\'' +
                ", color='" + color + '\'' +
                ", type='" + type + '\'' +
                ", penCode='" + penCode + '\'' +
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

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getPenCode() {
        return penCode;
    }

    public void setPenCode(String penCode) {
        this.penCode = penCode;
    }
}
