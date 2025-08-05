package com.Pencil.Pencil.Controller;

import com.Pencil.Pencil.Dto.APIResponseDto;
import com.Pencil.Pencil.Dto.PencileDto;
import com.Pencil.Pencil.Services.PencileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/Pencil")
public class PencileController {
    @Autowired
    private PencileService pencileService;

    @PostMapping("/savepencil")
    public ResponseEntity<PencileDto>savePencil(@RequestBody PencileDto pencileDto){
        PencileDto pencileDto1=pencileService.savepencile(pencileDto);
        return new ResponseEntity<>(pencileDto1, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<APIResponseDto>getPencil(@PathVariable Long id){
        APIResponseDto apiResponseDto=pencileService.getpencile(id);
        return new ResponseEntity<>(apiResponseDto,HttpStatus.OK);
    }
}
