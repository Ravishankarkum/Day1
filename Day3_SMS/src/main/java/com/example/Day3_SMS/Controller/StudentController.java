package com.example.Day3_SMS.Controller;


import com.example.Day3_SMS.Model.StudentModel;
import com.example.Day3_SMS.Service.StudentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service){
        this.service=service;

    }

    // create function api
    @PostMapping ("add-student/")
    public StudentModel addstudent( @Valid @RequestBody StudentModel student){
        return service.addstudent(student);
    }

    // Display Students
    @GetMapping("/students")
    public List<StudentModel> getStudents(){
        return service.getStudents();
    }
    @PutMapping("/update/{id}")
    public StudentModel updateStudent(@PathVariable String id,@RequestBody StudentModel student){
        return service.updateStudent(id,student);
    }
   //delete
   @DeleteMapping("/delete/{id}")
   public String deleteStudent(@PathVariable String id) {
       service.deleteStudent(id);
       return "Student deleted successfully";
   }
}
