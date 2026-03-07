package com.example.hackathonBackend.controller;


import com.example.hackathonBackend.services.GeoapifyApiService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/places")
public class PlaceController {
    @Autowired
    private GeoapifyApiService geoapifyApiService;

    public String nearbyHospital(
            @RequestParam double lon,
            @RequestParam double lat,
            @RequestParam String type
    ){
        return geoapifyApiService.findNearby(type,lat,lon);
    }
}
