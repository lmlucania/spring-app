// web/src/main/java/com/example/springboot/HomeController.java
package com.example.springboot;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class HomeController {
    @Autowired
    private JdbcTemplate jdbcTemplate;

    @GetMapping
    public String home() {
        return "Spring Boot is running!";
    }

    @GetMapping("/test-connection")
    public String testConnection() {
        try {
            jdbcTemplate.execute("SELECT 1");
            return "OK";
        } catch (Exception e) {
            return "NG: " + e.getMessage();
        }
    }
}