package com.example.weatherapp.dto;

import lombok.*;

@Getter
@Setter
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Root{
    public Location location;
    public Current current;
    public Forecast forecast;
}