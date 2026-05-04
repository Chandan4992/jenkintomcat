package com.jenkindemo.jenkintomcat;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ChandanController {

    @GetMapping("/chandan")
    public String getChandan() {
        return "<h1>Hello, Chandan!</h1>";
    }
}