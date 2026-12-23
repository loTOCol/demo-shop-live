package com.demo.order;

import java.util.List;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderCancelController {
    private final OrderService orderService;

    public OrderCancelController(OrderService service) { orderService = service; }

    @GetMapping("/cancelable")
    public List<OrderResponse> list(@RequestParam long memberId) {
        return orderService.findCancelableOrders(memberId);
    }

    @PostMapping("/{id}/cancel")
    public int cancelOrder(@PathVariable long id, @RequestBody CancelRequest request) {
        return orderService.cancelOrder(id, request);
    }
}
