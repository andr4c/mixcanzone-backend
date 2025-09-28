package com.demo.mixcanzonebackend.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.demo.mixcanzonebackend.dto.DogApiDTO;

@Service
public class DogAPIService {
    private final RestTemplate restTemplate;

    @Autowired
    public DogAPIService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public DogApiDTO getDogPic() {
        return restTemplate.getForObject("https://dog.ceo/api/breeds/image/random", DogApiDTO.class);
    }
}
