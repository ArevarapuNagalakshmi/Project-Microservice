package com.TeamLeader.TeamLeader.Services;

import com.TeamLeader.TeamLeader.Dto.APIResponseDto;
import com.TeamLeader.TeamLeader.Dto.ManagerDto;
import com.TeamLeader.TeamLeader.Dto.TeamLeadDto;
import com.TeamLeader.TeamLeader.Entity.TeamLeadEntity;
import com.TeamLeader.TeamLeader.Repository.TeamLeadRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class TeamLeadService {
    @Autowired
    private TeamLeadRepo teamLeadRepo;
//    @Autowired
//    private RestTemplate restTemplate;
//    @Autowired
//    private WebClient webClient;
    @Autowired
    private APIClient apiClient;

    public TeamLeadDto saveTeamlead(TeamLeadDto teamLeadDto){
        TeamLeadEntity teamLeadEntity=new TeamLeadEntity(
                teamLeadDto.getId(),
                teamLeadDto.getName(),
                teamLeadDto.getRole(),
                teamLeadDto.getSalary(),
                teamLeadDto.getManagerCode()
        );
        TeamLeadEntity teamLeadEntity1=teamLeadRepo.save(teamLeadEntity);
        TeamLeadDto teamLeadDto1=new TeamLeadDto(
                teamLeadEntity1.getId(),
                teamLeadEntity1.getName(),
                teamLeadEntity1.getRole(),
                teamLeadEntity1.getSalary(),
                teamLeadEntity1.getManagerCode()
        );

        return teamLeadDto1;
    }

    public APIResponseDto getTeamlead(Long id){
        TeamLeadEntity teamLeadEntity=teamLeadRepo.findByid(id);
//        ResponseEntity<ManagerDto> responseEntity=restTemplate.getForEntity("http://localhost:1949/Manager/"+teamLeadEntity.getManagerCode()
//               ,ManagerDto.class);
//        ManagerDto managerDto=responseEntity.getBody();

//       ManagerDto managerDto=webClient.get()
//                .uri("http://localhost:1949/Manager/"+teamLeadEntity.getManagerCode())
//                .retrieve()
//                .bodyToMono(ManagerDto.class)
//                .block();

        ManagerDto managerDto=apiClient.getManager(teamLeadEntity.getManagerCode());

        TeamLeadDto teamLeadDto=new TeamLeadDto(
                teamLeadEntity.getId(),
                teamLeadEntity.getName(),
                teamLeadEntity.getRole(),
                teamLeadEntity.getSalary(),
                teamLeadEntity.getManagerCode()
        );
        APIResponseDto apiResponseDto=new APIResponseDto();
        apiResponseDto.setManagerDto(managerDto);
        apiResponseDto.setTeamLeadDto(teamLeadDto);
        return apiResponseDto;
    }
}
