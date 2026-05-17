package com.example.b1.service.impl;

import com.example.b1.model.entity.Product;
import com.example.b1.service.ProductService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {

    @Override
    public List<Product> getHotProducts() {
        List<Product> products = new ArrayList<>();
        products.add(new Product("HP001", "Áo thun 'Code is Life'", 199.000));
        products.add(new Product("HP002", "Móc khóa 'Bug Free'", 99.000));
        return products;
    }
}