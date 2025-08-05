package com.Pen.Pen.Controller;

import com.Pen.Pen.Dto.PenDto;
import com.Pen.Pen.Services.PenServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/Pens")
public class PenController {
    @Autowired
    private PenServices penServices;

    @PostMapping("/savepens")
    public ResponseEntity<PenDto>savepen(@RequestBody PenDto penDto){
        PenDto penDto1=penServices.savePen(penDto);
        return new ResponseEntity<>(penDto1, HttpStatus.CREATED);
    }

    @GetMapping("/{penCode}")
    public ResponseEntity<PenDto>getpen(@PathVariable String penCode){
        PenDto penDto=penServices.getPen(penCode);
        return new ResponseEntity<>(penDto,HttpStatus.OK);
    }
}
