package com.Tree.Trees.Dto;

public class ApiResponseDto {
    private PlantDto plantDto;
    private TreeDto treeDto;

    public ApiResponseDto(PlantDto plantDto, TreeDto treeDto) {
        this.plantDto = plantDto;
        this.treeDto = treeDto;
    }

    public ApiResponseDto() {
    }

    public PlantDto getPlantDto() {
        return plantDto;
    }

    public void setPlantDto(PlantDto plantDto) {
        this.plantDto = plantDto;
    }

    public TreeDto getTreeDto() {
        return treeDto;
    }

    public void setTreeDto(TreeDto treeDto) {
        this.treeDto = treeDto;
    }
}
