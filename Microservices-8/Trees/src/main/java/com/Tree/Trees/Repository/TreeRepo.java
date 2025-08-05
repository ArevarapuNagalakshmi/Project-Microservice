package com.Tree.Trees.Repository;

import com.Tree.Trees.Entity.TreeEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TreeRepo extends JpaRepository<TreeEntity,Long> {
    TreeEntity findByid(Long id);
}
