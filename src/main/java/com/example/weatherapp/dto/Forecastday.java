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
public class Forecastday {
        public String date;
        public int date_epoch;
        public Day day;

}
