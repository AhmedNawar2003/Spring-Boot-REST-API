package com.product.product.controller;

import com.product.product.entity.Product;
import com.product.product.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/api/products")
public class ProductController {

    private final ProductService productService;

    @Autowired
    public ProductController(ProductService productService){
        this.productService = productService;
    }

    @GetMapping(path = "getProducts")
    public List<Product> findAllProducts(){
        return productService.getAllProducts();
    }
    @GetMapping(path = "/productByID/{id}")
    public Product getProduct(@PathVariable Integer id){
        return this.productService.getProductByID(id);
    }
    @GetMapping(path = "/productByName/{name}")
    public Product getProduct(@PathVariable String name){
        return this.productService.getProductByName(name);
    }

    @PostMapping(path ="addProduct")
    public Product addProduct(@RequestBody Product product) {
        return this.productService.saveProduct(product);
    }

    @PostMapping(path ="addProducts")
    public List<Product> addProducts(@RequestBody List<Product> products){
        return this.productService.saveProducts(products);
    }

    @DeleteMapping(path = "{id}")
    public void deleteProductByID(@PathVariable Integer id){
        this.productService.deleteProduct(id);
    }

    @PutMapping(path ="update")
    public Product updateProduct(@RequestBody Product product){
        return this.productService.updateProduct(product);
    }
}
