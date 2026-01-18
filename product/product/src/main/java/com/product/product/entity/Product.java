package com.product.product.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "PRODUCT_TBL")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Product_ID")
    private Integer id;
    @Column(name = "Product_Name")
    private String name;
    @Column(name = "Product_Quantity")
    private Integer quantity;
    @Column(name = "Product_Price")
    private Double price;
}
