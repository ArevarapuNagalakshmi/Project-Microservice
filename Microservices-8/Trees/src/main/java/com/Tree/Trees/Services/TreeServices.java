package com.Tree.Trees.Services;

import com.Tree.Trees.Dto.ApiResponseDto;
import com.Tree.Trees.Dto.PlantDto;
import com.Tree.Trees.Dto.TreeDto;
import com.Tree.Trees.Entity.TreeEntity;
import com.Tree.Trees.Repository.TreeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class TreeServices {
    @Autowired
    private TreeRepo treeRepo;
    //    @Autowired
//    public RestTemplate restTemplate;
//    @Autowired
//    private WebClient webClient;
    @Autowired
    private ApiClient apiClient;

    public TreeDto saveTree(TreeDto treeDto){
        TreeEntity treeEntity=new TreeEntity(
                treeDto.getId(),
                treeDto.getName(),
                treeDto.getType(),
                treeDto.getShape(),
                treeDto.getPlantCode()
        );
        TreeEntity treeEntity1=treeRepo.save(treeEntity);
        TreeDto treeDto1=new TreeDto(
                treeEntity1.getId(),
                treeEntity1.getName(),
                treeEntity1.getType(),
                treeEntity1.getShape(),
                treeDto.getPlantCode()
        );
        return treeDto1;
    }


    public ApiResponseDto getTree(Long id){
        TreeEntity treeEntity=treeRepo.findByid(id);
//        ResponseEntity<PlantDto> responseEntity=restTemplate.getForEntity("http://localhost:1945/Plants/"+treeEntity.getPlantCode()
//                ,PlantDto.class);
//        PlantDto plantDto=responseEntity.getBody();

//        PlantDto plantDto=webClient.get()
//                .uri("http://localhost:1945/Plants/"+treeEntity.getPlantCode())
//                .retrieve()
//                .bodyToMono(PlantDto.class)
//                .block();
        PlantDto plantDto=apiClient.getplant(treeEntity.getPlantCode());

        TreeDto treeDto1=new TreeDto(
                treeEntity.getId(),
                treeEntity.getName(),
                treeEntity.getType(),
                treeEntity.getShape(),
                treeEntity.getPlantCode()
        );
        ApiResponseDto apiResponseDto=new ApiResponseDto();
        apiResponseDto.setPlantDto(plantDto);
        apiResponseDto.setTreeDto(treeDto1);
        return apiResponseDto;
    }
}
