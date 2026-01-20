package com.example.Day3_SMS.Controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

    @GetMapping("/")
    public String student(){
        return "Homepage for Student";
    }

}
