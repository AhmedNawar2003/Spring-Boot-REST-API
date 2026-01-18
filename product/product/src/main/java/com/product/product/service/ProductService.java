package com.product.product.service;

import com.product.product.Repository.ProductRepository;
import com.product.product.entity.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repository;
    @Autowired
    public ProductService(ProductRepository repository){
        this.repository = repository;
    }

    //Get All Products
    public List<Product> getAllProducts(){
        return repository.findAll();
    }
    //Get Product By ID
    public Product getProductByID(Integer id){
        return repository.findById(id).orElse(null);
    }
    //Get Product By Name
    public Product getProductByName(String name){
        return repository.findByName(name);
    }

    public List<Product> saveProducts(List<Product> products){
        return repository.saveAll(products);
    }
    public Product saveProduct(Product product){
        return repository.save(product);
    }
    public String deleteProduct(Integer id){
        repository.deleteById(id);
        return "Product removed !! " + id;
    }
    public Product updateProduct(Product product) {
        Product existingProduct = repository.findById(product.getId()).orElse(null);
        assert existingProduct != null;
        existingProduct.setName(product.getName());
        existingProduct.setQuantity(product.getQuantity());
        existingProduct.setPrice(product.getPrice());
        return repository.save(existingProduct);
    }

}
