package com.example.configclient;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ConfigClientController {

    // Внедряем значение свойства из конфигурации
    // Синтаксис: ${имя.свойства:значение.по.умолчанию}
    @Value("${app.welcome-message: Oops! Welcome message not found!}")
    private String welcomeMessage;

    @Value("${my.secret: Oops! Secret not found!}")
    private String secretKey;

    @Value("${app.description: Oops! Description not found!}")
    private String description;

    // Метод будет доступен по URL /welcome
    @GetMapping("/welcome")
    public String getWelcomeMessage() {
        return welcomeMessage;
    }

    @GetMapping("/secret")
    public String getSecretKey() {
        return secretKey;
    }

    @GetMapping("/description")
    public String getDescription() {
        return description;
    }
}