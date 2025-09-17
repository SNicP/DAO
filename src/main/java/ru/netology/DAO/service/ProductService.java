package ru.netology.DAO.service;

import org.springframework.stereotype.Service;
import ru.netology.DAO.repository.ProductRepository;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;


    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<String> getProductsNameByCustomerName(String name) {
        return productRepository.getProductNames(name);
    }
}
