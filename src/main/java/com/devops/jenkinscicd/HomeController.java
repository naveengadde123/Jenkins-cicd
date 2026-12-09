
package com.devops.jenkinscicd;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "Welcome to Jenkins CI/CD Project! Application deployed successfully.";
    }

    @GetMapping("/version")
    public String version() {
        return "Application Version: 1.0";
    }

    @GetMapping("/health")
    public String health() {
        return "Application is running successfully!";
    }
}
