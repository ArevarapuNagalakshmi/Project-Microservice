package com.Plant.Plants.Services;

import com.Plant.Plants.Dto.PlantDto;
import com.Plant.Plants.Entity.PlantEntity;
import com.Plant.Plants.Repository.PlantRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class PlantServices {
    @Autowired
    private PlantRepo plantRepo;


    public PlantDto savePlant(PlantDto plantDto){
        PlantEntity plantEntity=new PlantEntity(
                plantDto.getId(),
                plantDto.getName(),
                plantDto.getType(),
                plantDto.getLifespan(),
                plantDto.getPlantCode()
        );
        PlantEntity plantEntity1=plantRepo.save(plantEntity);
        PlantDto plantDto1=new PlantDto(
                plantEntity1.getId(),
                plantEntity1.getName(),
                plantEntity1.getType(),
                plantEntity1.getLifespan(),
                plantEntity1.getPlantCode()
        );
        return plantDto1;
    }

    public PlantDto getPlant(String plantCode){
        PlantEntity plantEntity=plantRepo.findByplantCode(plantCode);
        PlantDto plantDto=new PlantDto(
                plantEntity.getId(),
                plantEntity.getName(),
                plantEntity.getType(),
                plantEntity.getLifespan(),
                plantEntity.getPlantCode()
        );
        return plantDto;

    }
}
