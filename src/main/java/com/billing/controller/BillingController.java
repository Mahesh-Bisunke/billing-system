package com.billing.controller;



import com.billing.dto.InvoiceRequest;
import com.billing.entity.*;
import com.billing.service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/billing")
public class BillingController {

    @Autowired private ProductService productService;
    @Autowired private CustomerService customerService;
    @Autowired private InvoiceService invoiceService;

    // Product CRUD
    @PostMapping("/products")
    public ProductEntity createProduct(@RequestBody ProductEntity product) {
        return productService.createProduct(product);
    }

    @GetMapping("/products")
    public List<ProductEntity> getProducts() {
        return productService.getAllProducts();
    }

    @PutMapping("/products/{id}")
    public ProductEntity updateProduct(@PathVariable long id, @RequestBody ProductEntity product) {
        return productService.updateProduct(id, product);
    }

    @DeleteMapping("/products/{id}")
    public void deleteProduct(@PathVariable long id) {
        productService.deleteProduct(id);
    }

    // Customer CRUD
    @PostMapping("/customers")
    public CustomerEntity createCustomer(@RequestBody CustomerEntity customer) {
        return customerService.createCustomer(customer);
    }

    @GetMapping("/customers")
    public List<CustomerEntity> getCustomers() {
        return customerService.getAllCustomers();
    }

    @PutMapping("/customers/{id}")
    public CustomerEntity updateCustomer(@PathVariable int id, @RequestBody CustomerEntity customer) {
        return customerService.updateCustomer(id, customer);
    }

    @DeleteMapping("/customers/{id}")
    public void deleteCustomer(@PathVariable int id) {
        customerService.deleteCustomer(id);
    }

    // Invoice Creation
    @PostMapping("/invoices")
    public InvoiceEntity createInvoice(@RequestBody InvoiceRequest request) {
        return invoiceService.createInvoice(
                request.getCustomer(),
                request.getItems(),
                request.getDiscount(),
                request.isPercentage()
        );
    }
}



