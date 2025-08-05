package com.Plant.Plants.Controller;

import com.Plant.Plants.Dto.PlantDto;
import com.Plant.Plants.Services.PlantServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/Plants")
public class PlantController {
    @Autowired
    private PlantServices plantServices;


    @PostMapping("/savePlants")
    public ResponseEntity<PlantDto>saveplants(@RequestBody PlantDto plantDto){
        PlantDto plantDto1=plantServices.savePlant(plantDto);
        return new ResponseEntity<>(plantDto1, HttpStatus.CREATED);
    }

    @GetMapping("/{plantCode}")
    public ResponseEntity<PlantDto>getplants(@PathVariable String plantCode){
        PlantDto plantDto=plantServices.getPlant(plantCode);
        return new ResponseEntity<>(plantDto,HttpStatus.OK);
    }
}
