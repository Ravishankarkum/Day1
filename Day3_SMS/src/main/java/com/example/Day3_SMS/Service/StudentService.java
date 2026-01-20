package com.example.Day3_SMS.Service;

import com.example.Day3_SMS.Model.StudentModel;
import com.example.Day3_SMS.Repository.StudentRepository;
import org.springframework.stereotype.Service;

@Service
public class StudentService {


    private final StudentRepository repository;

    public StudentService (StudentRepository repository){
        this.repository=repository;
    }

    //create
    public StudentModel addstudent(StudentModel student){
        return repository.save(student);
    }
}
