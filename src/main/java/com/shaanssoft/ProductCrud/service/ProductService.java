package com.shaanssoft.ProductCrud.service;

import com.shaanssoft.ProductCrud.entity.Product;
import com.shaanssoft.ProductCrud.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private final ProductRepo productRepo;

    @Autowired
    ProductService(ProductRepo productRepo) {
        this.productRepo = productRepo;
    }

    public Product addProduct(Product product) {
        return productRepo.save(product);
    }

    public List<Product> addAllProducts(List<Product> products) {
        return productRepo.saveAll(products);
    }

    public Product getProductById(Integer id) {
        return productRepo.findById(id).orElse(null);
    }

    public Product getProductByName(String name) {
        return productRepo.findByName(name).orElse(null);
    }

    public List<Product> getAllProducts() {
        return productRepo.findAll();
    }

    public Product updateProduct(Product product) {
        Product current = productRepo.findById(product.getId()).orElse(null);
        if (current != null) {
            current.setName(product.getName());
            current.setQuantity(product.getQuantity());
            current.setPrice(product.getPrice());
            return productRepo.save(current);
        }
        return null;
    }

    public String deleteProductById(Integer id) {
        Product current = productRepo.findById(id).orElse(null);
        if (current != null) {
            productRepo.delete(current);
            return "Product Deleted with id: " + id;
        } else {
            return "Product not found with id: " + id;
        }
    }

}
