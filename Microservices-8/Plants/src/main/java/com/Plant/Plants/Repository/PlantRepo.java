package com.Plant.Plants.Repository;

import com.Plant.Plants.Entity.PlantEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PlantRepo extends JpaRepository<PlantEntity,String> {
    PlantEntity findByplantCode(String plantCode);
}
