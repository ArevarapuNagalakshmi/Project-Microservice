package com.Pencil.Pencil.Services;

import com.Pencil.Pencil.Dto.PenDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "Pen", url = "http://localhost:1956/Pens/")

public interface APIClient {
    @GetMapping("{penCode}")
    PenDto getPens(@PathVariable String penCode);
}


