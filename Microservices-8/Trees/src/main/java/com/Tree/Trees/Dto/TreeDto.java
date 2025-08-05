package com.Tree.Trees.Dto;

import java.util.Objects;

public class TreeDto {
    private Long id;
    private String name;
    private String type;
    private String shape;
    private String plantCode;

    public TreeDto(Long id, String name, String type, String shape, String plantCode) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.shape = shape;
        this.plantCode = plantCode;
    }

    public TreeDto() {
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
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        TreeDto treeDto = (TreeDto) o;
        return Objects.equals(id, treeDto.id) && Objects.equals(name, treeDto.name) && Objects.equals(type, treeDto.type) && Objects.equals(shape, treeDto.shape) && Objects.equals(plantCode, treeDto.plantCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, type, shape, plantCode);
    }

    @Override
    public String toString() {
        return "TreeDto{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", type='" + type + '\'' +
                ", shape='" + shape + '\'' +
                ", plantCode='" + plantCode + '\'' +
                '}';
    }
}
