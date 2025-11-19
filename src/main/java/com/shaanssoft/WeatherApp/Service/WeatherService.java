package com.shaanssoft.WeatherApp.Service;

import com.shaanssoft.WeatherApp.Entity.Weather;
import com.shaanssoft.WeatherApp.Repository.WeatherRepo;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.interceptor.KeyGenerator;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;
import java.util.Optional;

@Service
public class WeatherService {
    private final WeatherRepo weatherRepo;

    @Autowired
    WeatherService(WeatherRepo weatherRepo) {
        this.weatherRepo = weatherRepo;
    }

    public Weather addWeather(Weather weather) {
        return weatherRepo.save(weather);
    }

    @Cacheable(value = "weather", key = "#id")
    public Weather getWeatherById(long id) {
        Optional<Weather> weather = weatherRepo.findById(id);
        if (weather.isPresent()) {
            return weather.get();
        } else {
            throw new RuntimeException("Weather Not Found by Id: " + id);
        }
    }

    @Cacheable(value = "weather", key = "#city")
    public Weather getWeatherByCity(String city) {
        Optional<Weather> weather = weatherRepo.findByCity(city);
        if (weather.isPresent()) {
            return weather.get();
        } else {
            throw new RuntimeException("Weather Not Found by Name: " + city);
        }
    }

    @CachePut(value = "weather", key = "#city")
    public Weather updateWeather(String city, String forecast) {
        Optional<Weather> weather =  weatherRepo.findByCity(city);
        if(weather.isPresent()) {
            weather.get().setForecast(forecast);
            weatherRepo.save(weather.get());
            return weather.get();
        } else {
            throw new RuntimeException("Invalid City Name");
        }
    }


    public List<Weather> getAll() {
        return weatherRepo.findAll();
    }

    @Transactional
    @CacheEvict(value = "weather", key = "#city")
    public void deleteWeather(String city) {
        weatherRepo.findByCity(city).ifPresent(weatherRepo::delete);
    }

}
