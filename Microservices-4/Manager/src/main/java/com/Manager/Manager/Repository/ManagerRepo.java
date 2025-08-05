package com.Manager.Manager.Repository;

import com.Manager.Manager.Entity.ManagerEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ManagerRepo extends JpaRepository<ManagerEntity,String> {
    ManagerEntity findBymanagerCode(String managerCode);
}
