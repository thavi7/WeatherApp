package com.example.weatherapp.dto;

import lombok.*;

@Getter
@Setter
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Condition{
    public String text;
    public String icon;
    public int code;
}
