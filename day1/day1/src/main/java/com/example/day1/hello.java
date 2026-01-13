package com.example.day1;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class hello {
    @GetMapping("/")
    public String Route1(){
        return "This is the First line";
    }
    @GetMapping("/1/")
    public String Route2(){
        return "This is the Second line";
    }
    @GetMapping("/2/")
    public String Route3(){
        return "This is the Third line";
    }

}
