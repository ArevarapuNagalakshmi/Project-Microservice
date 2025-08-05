package com.SchoolData.SchoolData.Services;

import com.SchoolData.SchoolData.Dto.APIResponseDto;
import com.SchoolData.SchoolData.Dto.CollegeDto;
import com.SchoolData.SchoolData.Dto.SchoolDto;
import com.SchoolData.SchoolData.Entity.SchoolEntity;
import com.SchoolData.SchoolData.Repository.SchoolRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class SchoolService {

    @Autowired
    private SchoolRepo schoolRepo;
//    @Autowired
//    private RestTemplate restTemplate;
//    @Autowired
//    private WebClient webClient;
    @Autowired
    private APIClient apiClient;

    public SchoolDto saveschool(SchoolDto schoolDto){
        SchoolEntity schoolEntity=new SchoolEntity(
                schoolDto.getId(),
                schoolDto.getName(),
                schoolDto.getLocation(),
                schoolDto.getFees(),
                schoolDto.getCollegeCode()
        );
        SchoolEntity schoolEntity1=schoolRepo.save(schoolEntity);
        SchoolDto schoolDto1=new SchoolDto(
                schoolEntity1.getId(),
                schoolEntity1.getName(),
                schoolEntity1.getLocation(),
                schoolEntity1.getFees(),
                schoolEntity1.getCollegeCode()
        );
        return schoolDto1;
    }



    public APIResponseDto getschool(Long id){
        SchoolEntity schoolEntity=schoolRepo.findByid(id);

//        ResponseEntity<CollegeDto> responseEntity = restTemplate.getForEntity(
//                "http://localhost:1951/College/" + schoolEntity.getCollegeCode(),
//                CollegeDto.class
//        );
        // CollegeDto collegeDto = responseEntity.getBody();


//        CollegeDto collegeDto=webClient.get()
//                .uri("http://localhost:1951/College/"+schoolEntity.getCollegeCode())
//                .retrieve()
//               .bodyToMono(CollegeDto.class)
//               .block();
        CollegeDto collegeDto=apiClient.getcollege(schoolEntity.getCollegeCode());

        SchoolDto schoolDto=new SchoolDto(
                schoolEntity.getId(),
                schoolEntity.getName(),
                schoolEntity.getLocation(),
                schoolEntity.getFees(),
                schoolEntity.getCollegeCode()
        );
        APIResponseDto apiResponseDto=new APIResponseDto();
        apiResponseDto.setCollegeDto(collegeDto);
        apiResponseDto.setSchoolDto(schoolDto);
        return apiResponseDto;
    }
}
