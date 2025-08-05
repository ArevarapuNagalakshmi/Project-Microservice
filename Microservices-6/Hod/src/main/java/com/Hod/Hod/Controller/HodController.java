package com.Hod.Hod.Controller;

import com.Hod.Hod.Dto.HodDto;
import com.Hod.Hod.Services.HodServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/Hods")
public class HodController {
    @Autowired
    private HodServices hodServices;

    @PostMapping("/saveHod")
    public ResponseEntity<HodDto>savehod(@RequestBody HodDto hodDto){
       HodDto hodDto1= hodServices.saveHod(hodDto);
       return new ResponseEntity<>(hodDto1, HttpStatus.CREATED);
    }

    @GetMapping("/{hodCode}")
    public ResponseEntity<HodDto>gethod(@PathVariable String hodCode){
        HodDto hodDto=hodServices.getHod(hodCode);
        return new ResponseEntity<>(hodDto,HttpStatus.OK);
    }
}
