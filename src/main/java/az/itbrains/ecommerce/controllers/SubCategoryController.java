package az.itbrains.ecommerce.controllers;

import az.itbrains.ecommerce.services.ProductService;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SubCategoryController {
    private final ProductService productService;

    public SubCategoryController(ProductService productService) {
        this.productService = productService;
    }
}
