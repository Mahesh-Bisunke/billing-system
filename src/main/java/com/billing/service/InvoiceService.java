package com.billing.service;


import com.billing.entity.*;
import com.billing.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class InvoiceService {

    @Autowired
    private InvoiceRepository invoiceRepo;

    @Autowired
    private ProductRepository productRepo;

    public InvoiceEntity createInvoice(CustomerEntity customer, List<InvoiceItemEntity> items,
                                       double discount, boolean isPercentage) {

        InvoiceEntity invoice = new InvoiceEntity();
        invoice.setCustomer(customer);
        invoice.setDate(LocalDate.now());

        double subtotal = 0.0;
        for (InvoiceItemEntity item : items) {
            ProductEntity product = productRepo.findById(item.getProduct().getProduct_id())
                    .orElseThrow(() -> new RuntimeException("Product not found"));
            item.setUnitprice(product.getPrice());
            item.setSubtotal(item.getQuantity() * product.getPrice());
            item.setInvoice(invoice);
            subtotal += item.getSubtotal();

            // decrease stock
            product.setStockquantity(product.getStockquantity() - item.getQuantity());
            productRepo.save(product);
        }

        invoice.setItems(items);
        invoice.setSubtotal(subtotal);
        invoice.setDiscount(discount);
        invoice.setPercentage(isPercentage);

        // apply discount
        double finalTotal = isPercentage ? subtotal - (subtotal * discount / 100) : subtotal - discount;
        invoice.setTotalamount(finalTotal);

        return invoiceRepo.save(invoice);
    }
}

