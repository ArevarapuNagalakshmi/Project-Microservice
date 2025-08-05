package com.TeamLeader.TeamLeader.Repository;

import com.TeamLeader.TeamLeader.Entity.TeamLeadEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TeamLeadRepo extends JpaRepository<TeamLeadEntity,Long> {
    TeamLeadEntity findByid(Long id);
}
