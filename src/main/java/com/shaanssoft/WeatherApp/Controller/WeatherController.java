package com.shaanssoft.WeatherApp.Controller;

import com.shaanssoft.WeatherApp.Entity.Weather;
import com.shaanssoft.WeatherApp.Service.CacheInspectionService;
import com.shaanssoft.WeatherApp.Service.WeatherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class WeatherController {

    private final WeatherService weatherService;
    private final CacheInspectionService cacheInspectionService;

    @Autowired
    WeatherController(WeatherService weatherService, CacheInspectionService cacheInspectionService) {
        this.weatherService = weatherService;
        this.cacheInspectionService = cacheInspectionService;
    }

    @GetMapping("/cacheData")
    public void printCacheContent(@RequestParam String cacheName) {
        cacheInspectionService.printCacheContents(cacheName);
    }

    @PostMapping("/addWeather")
    ResponseEntity<Weather> addWeather(@RequestBody Weather weather) {
        return ResponseEntity.ok(weatherService.addWeather(weather));
    }

    @PostMapping("/updateWeather")
    ResponseEntity<Weather> updateWeather(@RequestParam String city, @RequestParam String forecast) {
        return ResponseEntity.ok(weatherService.updateWeather(city, forecast));
    }


    @GetMapping("/getWeatherById/{id}")
    public ResponseEntity<Weather> getWeatherById(@PathVariable long id) {
        return ResponseEntity.ok(weatherService.getWeatherById(id));
    }

    @GetMapping("/getWeatherByCity/{city}")
    public ResponseEntity<Weather> getWeatherByCity(@PathVariable String city) {
        return ResponseEntity.ok(weatherService.getWeatherByCity(city));
    }

    @GetMapping("/getAll")
    public ResponseEntity<List<Weather>> getAll() {
        return ResponseEntity.ok(weatherService.getAll());
    }

    @GetMapping("/health")
    public ResponseEntity<String> getHealth() {
        return ResponseEntity.ok("Healthy");
    }

}
