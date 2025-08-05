package com.Manager.Manager.Controller;

import com.Manager.Manager.Dto.ManagerDto;
import com.Manager.Manager.Services.ManagerServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/Manager")
public class ManagerController {

    @Autowired
    private ManagerServices managerServices;

    @PostMapping("/saveManager")
    public ResponseEntity<ManagerDto>savemanager(@RequestBody ManagerDto managerDto){
        ManagerDto managerDto1=managerServices.saveManager(managerDto);
        return new ResponseEntity<>(managerDto1,HttpStatus.CREATED);
    }

    @GetMapping("/{managerCode}")
    public ResponseEntity<ManagerDto>getmanager(@PathVariable String managerCode){
        ManagerDto managerDto=managerServices.getManager(managerCode);
        return new ResponseEntity<>(managerDto,HttpStatus.OK);
    }
}
