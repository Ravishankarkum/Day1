package com.example.New_project.Service;


import com.example.New_project.Model.ProductModel;
import com.example.New_project.Repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class ProductService {

    private final ProductRepository repository;
    public ProductService (ProductRepository repository){
        this.repository=repository;
}
    //create
    public ProductModel addProduct(ProductModel product){
        return repository.save(product);
    }
    //display
    public List<ProductModel> getProducts() {
        return repository.findAll();
    }

    //update
    public ProductModel updateProduct(String id,ProductModel product){
        ProductModel existingProduct
                =repository.findById(id)
                .orElseThrow(() ->new RuntimeException("No product found"));
        existingProduct.setProduct_name(product.getProduct_name());
        existingProduct.setPrice(product.getPrice());
        existingProduct.setDescription(product.getDescription());
        existingProduct.setQuantity(product.getQuantity());


        return repository.save(existingProduct);

    }
    // delete
    public void deleteProduct(String id) {

        repository.deleteById(id);
    }

}