package com.billing.dto;

import com.billing.entity.CustomerEntity;
import com.billing.entity.InvoiceItemEntity;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class InvoiceRequest {
    private CustomerEntity customer;
    private List<InvoiceItemEntity> items;
    private double discount;
    private boolean isPercentage;


}
