package com.Pencil.Pencil.Services;

import com.Pencil.Pencil.Dto.APIResponseDto;
import com.Pencil.Pencil.Dto.PenDto;
import com.Pencil.Pencil.Dto.PencileDto;
import com.Pencil.Pencil.Entity.PencilEntity;
import com.Pencil.Pencil.Repository.PencileRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class PencileService {
    @Autowired
    private PencileRepo pencileRepo;
//    @Autowired
//    private RestTemplate restTemplate;
//@Autowired
//private WebClient webClient;
    @Autowired
    private APIClient apiClient;


    public PencileDto savepencile(PencileDto pencileDto){
        PencilEntity pencilEntity=new PencilEntity(
                pencileDto.getId(),
                pencileDto.getName(),
                pencileDto.getMaterial(),
                pencileDto.getColor(),
                pencileDto.getType(),
                pencileDto.getPenCode()
        );
        PencilEntity pencilEntity1=pencileRepo.save(pencilEntity);
        PencileDto pencileDto1=new PencileDto(
                pencilEntity1.getId(),
                pencilEntity1.getName(),
                pencilEntity1.getMaterial(),
                pencilEntity1.getColor(),
                pencilEntity1.getType(),
                pencilEntity1.getPenCode()
        );
        return pencileDto1;
    }

    public APIResponseDto getpencile(Long id){
        PencilEntity pencilEntity=pencileRepo.findByid(id);
//        ResponseEntity<PenDto> responseEntity=restTemplate.getForEntity("http://localhost:1956/Pens/"+pencilEntity.getPenCode()
//                ,PenDto.class);
//        PenDto penDto=responseEntity.getBody();
//        PenDto penDto=webClient.get()
//                .uri("http://localhost:1956/Pens/"+pencilEntity.getPenCode())
//                .retrieve()
//                .bodyToMono(PenDto.class)
//                .block();
        PenDto penDto=apiClient.getPens(pencilEntity.getPenCode());


        PencileDto pencileDto=new PencileDto(
                pencilEntity.getId(),
                pencilEntity.getName(),
                pencilEntity.getMaterial(),
                pencilEntity.getColor(),
                pencilEntity.getType(),
                pencilEntity.getPenCode()
        );
        APIResponseDto apiResponseDto=new APIResponseDto();
        apiResponseDto.setPenDto(penDto);
        apiResponseDto.setPencileDto(pencileDto);
        return apiResponseDto;
    }
}
