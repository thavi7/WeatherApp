package com.example.weatherapp.dto;

import lombok.*;
import org.springframework.stereotype.Component;


@Component
@Getter
@Setter
@Data
@NoArgsConstructor
@AllArgsConstructor
public class DayTemp {
    private String date;
    private double minTemp;
    private double avgTemp;
    private double maxTemp;
    private String condition;

}
