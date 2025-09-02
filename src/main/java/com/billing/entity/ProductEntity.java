package com.billing.entity;



import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class ProductEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long product_id;

    private String name;
    private String description;
    private int stockquantity;
    private double price;


}

