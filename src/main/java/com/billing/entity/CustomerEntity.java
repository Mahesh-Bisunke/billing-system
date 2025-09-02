package com.billing.entity;



import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
public class CustomerEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private String email;
    private String address;


    @OneToMany(mappedBy = "customer", cascade = CascadeType.ALL)
    private List<InvoiceEntity> invoices;


}

