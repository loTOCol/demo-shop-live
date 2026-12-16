package com.demo.product;

import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductService service;

    public ProductController(ProductService service) { this.service = service; }
    @GetMapping
    public List<ProductResponse> list() { return service.findProducts(); }
    @GetMapping("/{id}")
    public ProductResponse get(@PathVariable long id) { return service.findProduct(id); }
}
