package com.Pencil.Pencil.Dto;

import java.util.Objects;

public class PenDto {
    private Long id;
    private String name;
    private String material;
    private String color;
    private String type;
    private String penCode;


    public PenDto(Long id, String name, String material, String color, String type, String penCode) {
        this.id = id;
        this.name = name;
        this.material = material;
        this.color = color;
        this.type = type;
        this.penCode = penCode;
    }

    public PenDto() {
        super();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        PenDto penDto = (PenDto) o;
        return Objects.equals(id, penDto.id) && Objects.equals(name, penDto.name) && Objects.equals(material, penDto.material) && Objects.equals(color, penDto.color) && Objects.equals(type, penDto.type) && Objects.equals(penCode, penDto.penCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, material, color, type, penCode);
    }

    @Override
    public String toString() {
        return "PenDto{" +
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
