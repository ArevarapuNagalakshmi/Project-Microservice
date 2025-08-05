package com.TeamLeader.TeamLeader.Controller;

import com.TeamLeader.TeamLeader.Dto.APIResponseDto;
import com.TeamLeader.TeamLeader.Dto.TeamLeadDto;
import com.TeamLeader.TeamLeader.Services.TeamLeadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/TeamLead")
public class TeamLeadController {

    @Autowired
    private TeamLeadService teamLeadService;

    @PostMapping("/saveTeamLead")
    public ResponseEntity<TeamLeadDto>saveteamlead(@RequestBody TeamLeadDto teamLeadDto){
        TeamLeadDto teamLeadDto1=teamLeadService.saveTeamlead(teamLeadDto);
        return new ResponseEntity<>(teamLeadDto1, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    public ResponseEntity<APIResponseDto>getteamlead(@PathVariable Long id){
        APIResponseDto apiResponseDto=teamLeadService.getTeamlead(id);
        return new ResponseEntity<>(apiResponseDto,HttpStatus.OK);
    }
}
