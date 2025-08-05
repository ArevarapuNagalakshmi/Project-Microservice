package com.Hod.Hod.Repository;

import com.Hod.Hod.Entity.HodEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HodRepo extends JpaRepository<HodEntity,String> {
    HodEntity findByhodCode(String hodCode);
}
