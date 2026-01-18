package com.example.weatherproject.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Weather {

//    @JsonProperty("name")
//    public String name;

    @JsonProperty("weather")
    public List<WeatherInfo> weather;

    @JsonProperty("main")
    public MainInfo mainInfo;

    @JsonProperty("wind")
    public Wind wind;

    public static class WeatherInfo {
        @JsonProperty("description")
        public String weatherDescription;
    }

    public static class MainInfo {
        @JsonProperty("temp")
        public Double temperature;

        @JsonProperty("feels_like")
        public Double feelsLike;

        @JsonProperty("temp_min")
        public Double minTemperature;

        @JsonProperty("temp_max")
        public Double maxTemperature;

        @JsonProperty("humidity")
        public Integer humidity;

    }

    public static class Wind {
        @JsonProperty("speed")
        public Double speed;

        @JsonProperty("deg")
        public Integer degrees;
    }

}
