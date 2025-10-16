package com.dev.weather.service;

import com.dev.weather.Model.WeatherInfo;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WeatherService {

    @Value("${weather.apiKey.value}")
    private String apiKey;

    public WeatherInfo getCurrentWeather(String city){
        String apiUrl = String.format("https://api.openweathermap.org/data/2.5/weather?q=%s&appid=%s", city, apiKey);
        ResponseEntity<WeatherInfo> response = new RestTemplate().getForEntity(apiUrl, WeatherInfo.class);
        if(response.getStatusCode().is2xxSuccessful()){
            return response.getBody();
        }
        return new WeatherInfo();
    }
}
