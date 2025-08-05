package com.TeamLeader.TeamLeader.Services;


import com.TeamLeader.TeamLeader.Dto.ManagerDto;
import com.TeamLeader.TeamLeader.Dto.TeamLeadDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "Manager", url = "http://localhost:1949/Manager/")
public interface APIClient {
        @GetMapping("{managerCode}")
        ManagerDto getManager(@PathVariable String managerCode);
    }

