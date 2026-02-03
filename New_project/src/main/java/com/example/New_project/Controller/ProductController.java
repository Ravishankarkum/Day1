package com.example.New_project.Controller;


import com.example.New_project.Model.ProductModel;
import com.example.New_project.Service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {
    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;

}
 @PostMapping("add-product/")
 public ProductModel addproduct(@RequestBody ProductModel product){
     return service.addProduct(product);
 }

    // Display Students
    @GetMapping("/products")
    public List<ProductModel> getProducts(){
        return service.getProducts();
    }
    @PutMapping("/update/{id}")
    public ProductModel updateProduct(@PathVariable String id,@RequestBody ProductModel product){
        return service.updateProduct(id,product);
    }
    @DeleteMapping("/delete/{id}")
    public String deleteProduct(@PathVariable String id) {
        service.deleteProduct(id);
        return "product deleted successfully";
    }
}
