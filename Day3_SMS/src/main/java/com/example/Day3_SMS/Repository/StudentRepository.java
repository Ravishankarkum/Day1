package com.example.Day3_SMS.Repository;

import com.example.Day3_SMS.Model.StudentModel;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface StudentRepository extends MongoRepository <StudentModel,String> {

}
