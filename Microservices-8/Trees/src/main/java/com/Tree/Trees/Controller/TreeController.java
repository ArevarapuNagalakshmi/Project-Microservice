package com.Tree.Trees.Controller;

import com.Tree.Trees.Dto.ApiResponseDto;
import com.Tree.Trees.Dto.TreeDto;
import com.Tree.Trees.Services.TreeServices;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/Trees")
public class TreeController {

    @Autowired
    private TreeServices treeServices;

    @PostMapping("/saveTrees")
    public ResponseEntity<TreeDto>saveTrees(@RequestBody TreeDto treeDto){
        TreeDto treeDto1=treeServices.saveTree(treeDto);
        return new ResponseEntity<>(treeDto1,HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponseDto>getTree(@PathVariable Long id){
        ApiResponseDto apiResponseDto=treeServices.getTree(id);
        return  new ResponseEntity<>(apiResponseDto,HttpStatus.OK);
    }
}

