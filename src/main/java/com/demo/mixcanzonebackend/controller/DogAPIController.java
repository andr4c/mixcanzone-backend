package com.demo.mixcanzonebackend.controller;

import com.demo.mixcanzonebackend.dto.DogApiDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.mixcanzonebackend.service.DogAPIService;

@RestController
@RequestMapping("/api/")
public class DogAPIController {

    private final DogAPIService dogAPIService;

    @Autowired
    public DogAPIController(DogAPIService dogAPIService) {
        this.dogAPIService = dogAPIService;
    }

    @GetMapping("/dog")
    public DogApiDTO getRandomDogPic() {
        return dogAPIService.getDogPic();
    }
}
