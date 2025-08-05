package com.Pen.Pen.Repository;

import com.Pen.Pen.Entity.PenEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PenRepo extends JpaRepository<PenEntity,String> {
    PenEntity findBypenCode(String penCode);
}
