package com.Hod.Hod.Services;

import com.Hod.Hod.Dto.HodDto;
import com.Hod.Hod.Entity.HodEntity;
import com.Hod.Hod.Repository.HodRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class HodServices {
    @Autowired
    private HodRepo hodRepo;

    public HodDto saveHod(HodDto hodDto){
        HodEntity hodEntity=new HodEntity(
                hodDto.getId(),
                hodDto.getName(),
                hodDto.getBranch(),
                hodDto.getSubject(),
                hodDto.getSalary(),
                hodDto.getHodCode()
        );
        HodEntity hodEntity1=hodRepo.save(hodEntity);
        HodDto hodDto1=new HodDto(
                hodEntity1.getId(),
                hodEntity1.getName(),
                hodEntity1.getBranch(),
                hodEntity1.getSubject(),
                hodEntity1.getSalary(),
                hodEntity1.getHodCode()
        );
        return hodDto1;
    }


    public HodDto getHod(String hodCode){
        HodEntity hodEntity=hodRepo.findByhodCode(hodCode);
        HodDto hodDto=new HodDto(
                hodEntity.getId(),
                hodEntity.getName(),
                hodEntity.getBranch(),
                hodEntity.getSubject(),
                hodEntity.getSalary(),
                hodEntity.getHodCode()
        );
        return hodDto;
    }
}
