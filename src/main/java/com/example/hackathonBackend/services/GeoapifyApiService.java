package com.example.hackathonBackend.services;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class GeoapifyApiService {

    @Value("${geoapify.api.key}")
    private String API_KEY;
    public String findNearby(String category, double lat, double lon) {

        String url = "https://api.geoapify.com/v2/places" +
                "?categories=" + category +
                "&filter=circle:" + lon + "," + lat + ",2000" +
                "&limit=10" +
                "&apiKey=" + API_KEY;

        RestTemplate restTemplate = new RestTemplate();
        return restTemplate.getForObject(url, String.class);
    }

}
