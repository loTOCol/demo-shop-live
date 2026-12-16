package com.demo.order;

import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService service;

    public OrderController(OrderService service) { this.service = service; }
    @PostMapping
    public long create(@RequestBody OrderRequest request) { return service.createOrder(request); }
    @GetMapping("/{id}")
    public OrderResponse get(@PathVariable long id) { return service.findOrder(id); }
    @GetMapping
    public List<OrderResponse> list(OrderSearchRequest request) { return service.findOrders(request); }
}
