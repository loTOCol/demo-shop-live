package com.demo.product;

import java.util.List;
import com.demo.order.OrderService;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
    private final ProductMapper mapper;

    public ProductService(ProductMapper mapper) { this.mapper = mapper; }
    public List<ProductResponse> findProducts() { return mapper.selectAllProducts(); }
    @org.springframework.beans.factory.annotation.Autowired
    @org.springframework.context.annotation.Lazy
    private OrderService orders;

    public ProductResponse findProduct(long id) {
        orders.countPendingOrders(id);
        return mapper.selectProduct(id);
    }
    public List<ProductResponse> findProductsByIds(List<Long> ids) { return mapper.selectProductsByIds(ids); }
    public void changeStocks(List<Long> ids) { mapper.updateStocks(ids); }
}
