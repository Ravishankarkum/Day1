package com.example.Day2_New.Project.Controller;

import com.example.Day2_New.Project.Model.Studentmodel;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.*;
@RestController
public class Home {
    @GetMapping("about/")
  public List<Studentmodel> getStudent(){
        ArrayList<Studentmodel> student=new ArrayList<>();
        student.add(new Studentmodel(1, "Ravi", "xyz@gmail.com"));
        student.add(new Studentmodel(2, "Rahul", "x1y1z1@gmail.com"));
        student.add(new Studentmodel(3, "Himanshu", "x2y2z2@gmail.com"));
        student.add(new Studentmodel(4, "Mahesh", "x3y3z3@gmail.com"));
        student.add(new Studentmodel(5, "Shubham", "x4y4z4@gmail.com"));
        return student;

    }

}
