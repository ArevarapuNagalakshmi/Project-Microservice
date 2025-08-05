package com.Manager.Manager.Services;

import com.Manager.Manager.Dto.ManagerDto;
import com.Manager.Manager.Entity.ManagerEntity;
import com.Manager.Manager.Repository.ManagerRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ManagerServices {

    @Autowired
    private ManagerRepo managerRepo;

    public ManagerDto saveManager(ManagerDto managerDto){
        ManagerEntity managerEntity=new ManagerEntity(
                managerDto.getId(),
                managerDto.getName(),
                managerDto.getProject(),
                managerDto.getSalary(),
                managerDto.getManagerCode()
        );
        ManagerEntity managerEntity1=managerRepo.save(managerEntity);
        ManagerDto managerDto1=new ManagerDto(
                managerEntity1.getId(),
                managerEntity1.getName(),
                managerEntity1.getProject(),
                managerEntity1.getSalary(),
                managerEntity1.getManagerCode()
        );

        return managerDto1;
    }

    public ManagerDto getManager(String managerCode){
        ManagerEntity managerEntity=managerRepo.findBymanagerCode(managerCode);
        ManagerDto managerDto=new ManagerDto(
                managerEntity.getId(),
                managerEntity.getName(),
                managerEntity.getProject(),
                managerEntity.getSalary(),
                managerEntity.getManagerCode()
        );
        return managerDto;
    }
}
