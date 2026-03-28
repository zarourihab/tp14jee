package ma.ens.springbash.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

    @GetMapping("/")
    public String home() {
        return "Application Spring Boot fonctionne";
    }

    @GetMapping("/ping")
    public String ping() {
        return "pong";
    }
}