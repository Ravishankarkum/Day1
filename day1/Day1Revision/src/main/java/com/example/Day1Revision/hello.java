package com.example.Day1Revision;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class hello {
    @GetMapping("/")
    public String Route1() {
        return "Route1";
    }
    @GetMapping("/r1")
    public String Route2(){
        return "Route2";
    }
    @GetMapping("/r3")
        public String Route3(){
            return "Route3";
    }
    @GetMapping("/page")
    public String page(){
        return "Landing page";
    }

}
