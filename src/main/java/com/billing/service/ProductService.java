package com.billing.service;



import com.billing.entity.ProductEntity;
import com.billing.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepository repo;

    public ProductEntity createProduct(ProductEntity product) {
        return repo.save(product);
    }

    public List<ProductEntity> getAllProducts() {
        return repo.findAll();
    }

    public ProductEntity updateProduct(long id, ProductEntity newProduct) {
        return repo.findById(id).map(product -> {
            product.setName(newProduct.getName());
            product.setDescription(newProduct.getDescription());
            product.setStockquantity(newProduct.getStockquantity());
            product.setPrice(newProduct.getPrice());
            return repo.save(product);
        }).orElseThrow(() -> new RuntimeException("Product not found"));
    }

    public void deleteProduct(long id) {
        repo.deleteById(id);
    }
}

