package com.example.Day3_SMS.Controller;


import com.example.Day3_SMS.Model.StudentModel;
import com.example.Day3_SMS.Service.StudentService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service){
        this.service=service;

    }

    // create function api
    @PostMapping ("add-student/")
    public StudentModel addstudent(@RequestBody StudentModel student){
        return service.addstudent(student);
    }

}
