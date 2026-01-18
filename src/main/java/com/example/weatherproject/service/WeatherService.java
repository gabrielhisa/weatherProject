package com.example.weatherproject.service;

import com.example.weatherproject.model.Location;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service
public class WeatherService {

    @Value("${weatherAPI.api.key}")
    private String apiKey;

    private ArrayList<Location> locations;

    @Autowired
    public WeatherService(){};



    public void parseLocation() throws JsonProcessingException {
        String url = "http://api.openweathermap.org/geo/1.0/direct?q=Brasilia,DF,Brasil&limit=5&appid=" + apiKey;

        locations = new ArrayList<>();

        RestTemplate rest = new RestTemplate();
        List<String> response = rest.getForObject(url, List.class);

        for (Object i : response) {
            ObjectMapper mapper = new ObjectMapper();
            String jsonString = mapper.writeValueAsString(i);
            Location location = mapper.readValue(jsonString, Location.class);
            //System.out.println(location.toString());
            locations.add(location);
        }

        for (Location i : locations){
            System.out.println(i);
        }
    }


    /**
     * I NEED TO MAKE AN INDEPENDENT METHOD TO MAKE THE API CALL< NOT MAKE IT INSIDE THE PARSE CALL
     * THEN MAKE A NEW METHOD TO MAKE A WEATHER CALL BASED ON THE LOCATION CALL
     * AND THEN ANOTHER METHOD TO PARSE IT TO THE WEATHER POJO
     */


}
