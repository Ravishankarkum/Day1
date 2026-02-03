package com.example.New_project.Model;


import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "product")
public class ProductModel {
    @Id
    private String id;
    @NotBlank(message = "Name cannot be null")
    private String product_name;
    private int price;
    private String description;
    private int quantity;


}
