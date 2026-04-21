package com.zxm.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/weather")
public class WeatherController {

    private static final String SENIVERSE_API_KEY = "Sm03FUdHZN27N93EH";
    private static final String SENIVERSE_API_URL = "https://api.seniverse.com/v3/weather/now.json";

    private final RestTemplate restTemplate = new RestTemplate();

    /**
     * 获取实时天气
     * @param location 城市名称（如：上海、北京）或 "ip" 自动定位
     */
    @GetMapping("/now")
    public ResponseEntity<Map<String, Object>> getWeatherNow(
            @RequestParam(defaultValue = "shanghai") String location) {
        
        Map<String, Object> response = new HashMap<>();
        
        try {
            // URL编码城市名
            String encodedLocation = URLEncoder.encode(location, StandardCharsets.UTF_8);
            String url = String.format("%s?key=%s&location=%s&language=zh-Hans&unit=c",
                    SENIVERSE_API_URL, SENIVERSE_API_KEY, encodedLocation);
            
            @SuppressWarnings("unchecked")
            Map<String, Object> result = restTemplate.getForObject(url, Map.class);
            
            if (result != null && result.containsKey("results")) {
                @SuppressWarnings("unchecked")
                List<Map<String, Object>> results = (List<Map<String, Object>>) result.get("results");
                if (results != null && !results.isEmpty()) {
                    Map<String, Object> data = results.get(0);
                    
                    @SuppressWarnings("unchecked")
                    Map<String, Object> locationInfo = (Map<String, Object>) data.get("location");
                    @SuppressWarnings("unchecked")
                    Map<String, Object> now = (Map<String, Object>) data.get("now");
                    
                    if (locationInfo != null && now != null) {
                        Map<String, Object> weatherData = new HashMap<>();
                        weatherData.put("city", locationInfo.get("name"));
                        weatherData.put("temp", now.get("temperature"));
                        weatherData.put("text", now.get("text"));
                        weatherData.put("weatherCode", now.get("code"));
                        weatherData.put("humidity", now.get("humidity"));
                        weatherData.put("windDirection", now.get("wind_direction"));
                        weatherData.put("windScale", now.get("wind_scale"));
                        weatherData.put("feelsLike", now.get("feels_like"));
                        weatherData.put("lastUpdate", data.get("last_update"));
                        
                        response.put("code", 200);
                        response.put("msg", "success");
                        response.put("data", weatherData);
                        return ResponseEntity.ok(response);
                    }
                }
            }
            
            response.put("code", 500);
            response.put("msg", "Weather data parsing failed");
            return ResponseEntity.ok(response);
            
        } catch (Exception e) {
            e.printStackTrace();
            response.put("code", 500);
            response.put("msg", "Weather service error: " + e.getMessage());
            return ResponseEntity.ok(response);
        }
    }
}
