package com.example.configclient;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ConfigClientController {

    @Value("${app.welcome-message: Oops! Welcome message not found!}")
    private String welcomeMessage;

    @Value("${my.secret: Oops! Secret not found!}")
    private String secretKey;

    @Value("${app.description: Oops! Description not found!}")
    private String description;

    @Value("${app.version: Oops! Version not found!}")
    private String version;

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

    @GetMapping("/version")
    public String getVersion() {
        return version;
    }

    @GetMapping("/config-info")
    public String getConfigInfo() {
        return String.format("Welcome: %s, Description: %s, Version: %s, Secret: %s",
                welcomeMessage, description, version, secretKey);
    }

    @GetMapping("/health")
    public String health() {
        return "Config Client is running!";
    }
}