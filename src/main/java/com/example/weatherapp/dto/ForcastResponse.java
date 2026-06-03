package com.example.weatherapp.dto;

import lombok.*;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Getter
@Setter
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ForcastResponse {

    private WeatherResponse weatherResponse;
    private List<DayTemp> dayTemp;

}
