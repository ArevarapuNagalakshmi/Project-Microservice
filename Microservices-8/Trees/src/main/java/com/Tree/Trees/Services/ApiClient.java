package com.Tree.Trees.Services;

import com.Tree.Trees.Dto.PlantDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "Plants", url = "http://localhost:1945/Plants/")

public interface ApiClient {
    @GetMapping("{plantCode}")
        PlantDto getplant(@PathVariable String plantCode);
    }
