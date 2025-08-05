package com.CollegeData.CollegeData.Services;


import com.CollegeData.CollegeData.Dto.CollegeDto;
import com.CollegeData.CollegeData.Entity.CollegeEntity;
import com.CollegeData.CollegeData.Repository.CollegeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CollegeServices {
    @Autowired
    private CollegeRepo collegeRepo;

    public CollegeDto saveCollege(CollegeDto collegeDto){
        CollegeEntity collegeEntity=new CollegeEntity(
                collegeDto.getId(),
                collegeDto.getName(),
                collegeDto.getLocation(),
                collegeDto.getFees(),
                collegeDto.getCollegeCode()
        );
        CollegeEntity collegeEntity1=collegeRepo.save(collegeEntity);
        CollegeDto collegeDto1=new CollegeDto(
                collegeEntity1.getId(),
                collegeEntity1.getName(),
                collegeEntity1.getLocation(),
                collegeEntity1.getFees(),
                collegeEntity1.getCollegeCode()
        );
        return collegeDto1;
    }

    public CollegeDto getCollege(String collegeCode){
        CollegeEntity collegeEntity=collegeRepo.findBycollegeCode(collegeCode);
        CollegeDto collegeDto=new CollegeDto(
                collegeEntity.getId(),
                collegeEntity.getName(),
                collegeEntity.getLocation(),
                collegeEntity.getFees(),
                collegeEntity.getCollegeCode()
        );

        return collegeDto;
    }
}

