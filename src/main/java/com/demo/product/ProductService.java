package com.demo.product;

import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
    private final ProductMapper mapper;

    public ProductService(ProductMapper mapper) { this.mapper = mapper; }
    public List<ProductResponse> findProducts() { return mapper.selectAllProducts(); }
    public ProductResponse findProduct(long id) { return mapper.selectProduct(id); }
    public List<ProductResponse> findProductsByIds(List<Long> ids) { return mapper.selectProductsByIds(ids); }
    public void changeStocks(List<Long> ids) { mapper.updateStocks(ids); }
}
