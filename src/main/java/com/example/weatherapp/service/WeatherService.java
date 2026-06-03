package com.example.weatherapp.service;

import com.example.weatherapp.dto.*;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class WeatherService {

    @Value("${weather.api.key}")
    private String APIkey;

    @Value("${weather.api.url}")
    private String APIurl;

    @Value("${weather.api.forecast.url}")
    private String ForecastAPIurl;

    private RestTemplate template = new RestTemplate();
    private final WeatherResponse weatherResponse ;
    private final ForcastResponse forcastResponse;

    public WeatherResponse getData(String city){
        String url=APIurl+"?key="+APIkey+"&q="+city;
        Root response = template.getForObject(url, Root.class); //take data from url put to my root obj....
        weatherResponse.setCity(response.getLocation().getName());
        weatherResponse.setRegion(response.getLocation().getRegion());
        weatherResponse.setCountry(response.getLocation().getCountry());
        weatherResponse.setCondition(response.getCurrent().getCondition().getText());
        weatherResponse.setTemp(response.getCurrent().getTemp_c());
        return weatherResponse;
    }


    public ForcastResponse getForecast(String city, Long days) {
        WeatherResponse data = getData(city);
        forcastResponse.setWeatherResponse(data);

        String url=ForecastAPIurl+"?key="+APIkey+"&q="+city+"&days="+days;
        Root response = template.getForObject(url, Root.class);
        Forecast forecast = response.getForecast();
        ArrayList<Forecastday> forecastday = forecast.getForecastday();
        List<DayTemp> dayTemps=new ArrayList<>();

        for (Forecastday fs:forecastday){
            DayTemp d=new DayTemp();
              d.setDate(fs.getDate());
              d.setMaxTemp(fs.getDay().maxtemp_c);
              d.setMinTemp(fs.getDay().mintemp_c);
              d.setAvgTemp(fs.getDay().avgtemp_c);
              d.setCondition(fs.getDay().condition.getText());

              dayTemps.add(d);
        }

        forcastResponse.setDayTemp(dayTemps);
        return forcastResponse;
    }
}
