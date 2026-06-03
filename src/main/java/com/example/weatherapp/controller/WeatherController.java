package com.example.weatherapp.controller;

import com.example.weatherapp.dto.ForcastResponse;
import com.example.weatherapp.dto.ForcastResponse;
import com.example.weatherapp.dto.Root;
import com.example.weatherapp.dto.WeatherResponse;
import com.example.weatherapp.service.WeatherService;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/weather")
@RequiredArgsConstructor
public class WeatherController {

    private final WeatherService weatherService;

    @GetMapping("/{city}")
    public WeatherResponse getweather(@PathVariable String city){
        return weatherService.getData(city);
    }

    @GetMapping("/forecast")
    public ForcastResponse getForecast(@RequestParam String city, @RequestParam Long days){
        return weatherService.getForecast(city,days);
    }
}
