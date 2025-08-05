package com.Pencil.Pencil.Repository;

import com.Pencil.Pencil.Entity.PencilEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PencileRepo extends JpaRepository<PencilEntity,Long> {
    PencilEntity findByid(Long id);
}
