package com.example.weatherapp.dto;

import lombok.*;
import org.springframework.stereotype.Component;

import java.util.ArrayList;

@Component
@Getter
@Setter
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Forecast{
    public ArrayList<Forecastday> forecastday;
}