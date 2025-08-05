package com.Pen.Pen.Services;

import com.Pen.Pen.Dto.PenDto;
import com.Pen.Pen.Entity.PenEntity;
import com.Pen.Pen.Repository.PenRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PenServices {
    @Autowired
    private PenRepo penRepo;

    public PenDto savePen(PenDto penDto){
        PenEntity penEntity=new PenEntity(
                penDto.getId(),
                penDto.getName(),
                penDto.getMaterial(),
                penDto.getColor(),
                penDto.getType(),
                penDto.getPenCode()
        );
        PenEntity penEntity1=penRepo.save(penEntity);
        PenDto penDto1=new PenDto(
                penEntity1.getId(),
                penEntity1.getName(),
                penEntity1.getMaterial(),
                penEntity1.getColor(),
                penEntity1.getType(),
                penEntity1.getPenCode()
        );
        return penDto1;
    }



    public PenDto getPen(String penCode){
        PenEntity penEntity=penRepo.findBypenCode(penCode);
        PenDto penDto=new PenDto(
                penEntity.getId(),
                penEntity.getName(),
                penEntity.getMaterial(),
                penEntity.getColor(),
                penEntity.getType(),
                penEntity.getPenCode()
        );

        return penDto;
    }
}
