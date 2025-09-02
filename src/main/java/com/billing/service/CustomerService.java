package com.billing.service;



import com.billing.entity.CustomerEntity;
import com.billing.repository.CustomerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CustomerService {
    @Autowired
    private CustomerRepository repo;

    public CustomerEntity createCustomer(CustomerEntity customer) {
        return repo.save(customer);
    }

    public List<CustomerEntity> getAllCustomers() {
        return repo.findAll();
    }

    public CustomerEntity updateCustomer(int id, CustomerEntity newCustomer) {
        return repo.findById(id).map(cust -> {
            cust.setName(newCustomer.getName());
            cust.setEmail(newCustomer.getEmail());
            cust.setAddress(newCustomer.getAddress());
            return repo.save(cust);
        }).orElseThrow(() -> new RuntimeException("Customer not found"));
    }

    public void deleteCustomer(int id) {
        repo.deleteById(id);
    }
}

