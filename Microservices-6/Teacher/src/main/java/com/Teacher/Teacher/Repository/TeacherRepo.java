package com.Teacher.Teacher.Repository;

import com.Teacher.Teacher.Entity.TeacherEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TeacherRepo extends JpaRepository<TeacherEntity,Long> {
    TeacherEntity findByid(Long id);
}
