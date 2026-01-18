package com.example.weatherproject;

import com.example.weatherproject.model.Location;
import com.example.weatherproject.service.WeatherService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.core.env.Environment;
import org.springframework.web.client.RestTemplate;

import java.io.IOException;
import java.util.List;

@SpringBootApplication
public class WeatherprojectApplication {

	public static void main(String[] args) throws IOException {
		//SpringApplication.run(WeatherprojectApplication.class, args);

        // Testing purposes
        ConfigurableApplicationContext context =
                SpringApplication.run(WeatherprojectApplication.class, args);
        WeatherService weatherService = context.getBean(WeatherService.class);
        weatherService.parseLocation();

	}

}
