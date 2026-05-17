package com.example.b1.controller;

import com.example.b1.model.dto.response.ApiDataResponse;
import com.example.b1.model.entity.Product;
import com.example.b1.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    private final ProductService productService;

    @Autowired
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/hot-products")
    public ApiDataResponse<List<Product>> getHotProducts() {
        List<Product> products = productService.getHotProducts();

        return new ApiDataResponse<>(200, "Lấy danh sách sản phẩm hot thành công", products);
    }
}