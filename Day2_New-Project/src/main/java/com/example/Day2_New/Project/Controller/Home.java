package com.example.Day2_New.Project.Controller;

import com.example.Day2_New.Project.Model.Studentmodel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Home {
    @GetMapping("about/")
    public Studentmodel getStudent(){
        Studentmodel student=new Studentmodel(1,"Ravi","xyz@gmail.com");
        return student;
    }

}
