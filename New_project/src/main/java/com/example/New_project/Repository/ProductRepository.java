package com.example.New_project.Repository;




import com.example.New_project.Model.ProductModel;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface ProductRepository extends MongoRepository <ProductModel,String> {

}