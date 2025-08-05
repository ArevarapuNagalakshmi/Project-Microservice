package com.CollegeData.CollegeData.Repository;

import com.CollegeData.CollegeData.Entity.CollegeEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CollegeRepo extends JpaRepository<CollegeEntity,String>{
    CollegeEntity findBycollegeCode(String collegeCode);
}

