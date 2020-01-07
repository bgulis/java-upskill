package uk.co.objectivity.javaupskill.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/greeting")
public class SimpleController {
    @GetMapping
    String greeting() {
        return "Hello from Java Upskill App!";
    }
}