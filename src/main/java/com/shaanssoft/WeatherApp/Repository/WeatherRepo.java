package com.shaanssoft.WeatherApp.Repository;

import com.shaanssoft.WeatherApp.Entity.Weather;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface WeatherRepo extends JpaRepository<Weather, Long> {
    public Optional<Weather> findByCity(String city);
}
