package com.SchoolData.SchoolData.Repository;

import com.SchoolData.SchoolData.Entity.SchoolEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SchoolRepo extends JpaRepository<SchoolEntity,Long> {
    SchoolEntity findByid(Long id);
}
